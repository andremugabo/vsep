package com.auca.vsep.core.users.repository;

import com.auca.vsep.core.users.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface IUsersRepository extends JpaRepository<User, UUID> {

    /**
     * Find all users by their active status.
     */
    List<User> findByActive(Boolean active);

    /**
     * Find a user by email and password.
     * Note: Consider using proper password hashing and authentication instead of querying by password.
     */
    Optional<User> findByEmailAndPassword(String email, String password);

    /**
     * Count all users in the database.
     */
    @Query("SELECT COUNT(u) FROM User u")
    long countAllUsers();

    /**
     * Count users created within a date range.
     */
    @Query("SELECT COUNT(u) FROM User u WHERE u.createdAt BETWEEN :startDate AND :endDate")
    long countNewUsers(@Param("startDate") Date startDate,
                       @Param("endDate") Date endDate);

    /**
     * Get new user count trend grouped by a date pattern.
     * Pattern example: '%Y-%m' for monthly aggregation.
     */
    @Query("SELECT FUNCTION('DATE_FORMAT', u.createdAt, :pattern), COUNT(u) " +
            "FROM User u " +
            "WHERE u.createdAt BETWEEN :startDate AND :endDate " +
            "GROUP BY FUNCTION('DATE_FORMAT', u.createdAt, :pattern) " +
            "ORDER BY FUNCTION('DATE_FORMAT', u.createdAt, :pattern)")
    List<Object[]> getNewUserTrendData(@Param("pattern") String pattern,
                                       @Param("startDate") Date startDate,
                                       @Param("endDate") Date endDate);

    /**
     * Get active user trend data grouped by a date format.
     * Uses createdAt date but can be adapted to lastActive or other fields.
     */
    @Query("SELECT FUNCTION('DATE_FORMAT', u.createdAt, :dateFormat) as period, " +
            "COUNT(u) as count FROM User u " +
            "WHERE (:startDate IS NULL OR u.createdAt >= :startDate) " +
            "AND (:endDate IS NULL OR u.createdAt <= :endDate) " +
            "GROUP BY period ORDER BY period")
    List<Object[]> getActiveUserTrendData(@Param("dateFormat") String dateFormat,
                                          @Param("startDate") Date startDate,
                                          @Param("endDate") Date endDate);

    /**
     * Count active users within an optional lastActive date range.
     */
    @Query("SELECT COUNT(u) FROM User u WHERE u.active = true " +
            "AND (:startDate IS NULL OR u.lastActive >= :startDate) " +
            "AND (:endDate IS NULL OR u.lastActive <= :endDate)")
    long countActiveUsersByDateRange(@Param("startDate") Date startDate,
                                     @Param("endDate") Date endDate);

    /**
     * Count new users within an optional createdAt date range.
     */
    @Query("SELECT COUNT(u) FROM User u WHERE " +
            "(:startDate IS NULL OR u.createdAt >= :startDate) " +
            "AND (:endDate IS NULL OR u.createdAt <= :endDate)")
    long countNewUsersByDateRange(@Param("startDate") Date startDate,
                                  @Param("endDate") Date endDate);

    /**
     * Native query for user trend data using MySQL's DATE_FORMAT.
     * Use when you want direct DB-native functions and better performance.
     */
    @Query(value = "SELECT DATE_FORMAT(created_at, :dateFormat) as period, COUNT(*) as count " +
            "FROM users " +
            "WHERE (:startDate IS NULL OR created_at >= :startDate) " +
            "AND (:endDate IS NULL OR created_at <= :endDate) " +
            "GROUP BY period ORDER BY period",
            nativeQuery = true)
    List<Object[]> getUserTrendData(@Param("dateFormat") String dateFormat,
                                    @Param("startDate") Date startDate,
                                    @Param("endDate") Date endDate);
}
