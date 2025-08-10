package com.auca.vsep.core.users.service;

import com.auca.vsep.core.hearlthRequest.repository.IHearlthRequestRepository;
import com.auca.vsep.core.systemAlert.repository.ISystemAlertRepository;
import com.auca.vsep.core.umugandaEvent.repository.IUmugandaEventRepository;
import com.auca.vsep.core.users.model.User;
import com.auca.vsep.core.users.repository.IUsersRepository;
import lombok.RequiredArgsConstructor;
import org.hibernate.ObjectNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements IUserService {

    private final IUsersRepository usersRepository;
    private final IUmugandaEventRepository umugandaEventRepository;
    private final IHearlthRequestRepository hearlthRequestRepository;
    private final ISystemAlertRepository systemAlertRepository;

    @Override
    public User registerUser(User user) {
        return usersRepository.save(user);
    }

    @Override
    public User updateUser(User user) {
        if (usersRepository.existsById(user.getId())) {
            // Usually no need to set fields again if you pass the updated user.
            // But if you want to be explicit, do a fetch and update fields on existing entity.
            // Here, just saving the passed user.
            return usersRepository.save(user);
        }
        throw new ObjectNotFoundException(User.class, "User not found");
    }

    @Override
    public User getUserById(UUID id) {
        return usersRepository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException(User.class, "User not found"));
    }

    @Override
    public void delete(UUID id) {
        if (!usersRepository.existsById(id)) {
            throw new ObjectNotFoundException(User.class, "User not found");
        }
        usersRepository.deleteById(id);
    }

    @Override
    public List<User> getAllUsers() {
        return usersRepository.findAll();
    }

    @Override
    public List<User> getActiveUser(Boolean active) {
        return usersRepository.findByActive(active);
    }

    @Override
    public Optional<User> login(String email, String password) {
        return usersRepository.findByEmailAndPassword(email, password)
                .or(() -> Optional.empty()); // Returns Optional.empty() if not found
    }

    @Override
    public long countAllUsers() {
        return usersRepository.count();
    }

    @Override
    public long countUmugandaEvents() {
        return umugandaEventRepository.count();
    }

    @Override
    public long countHealthReports() {
        return hearlthRequestRepository.count();
    }

    @Override
    public long countActiveAlerts() {
        return systemAlertRepository.count();
    }


}
