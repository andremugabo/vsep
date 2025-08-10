package com.auca.vsep.controller.user;

import com.auca.vsep.core.util.umugandaEvent.ELocation;
import com.auca.vsep.core.util.securityAlert.EIssueType;
import com.auca.vsep.core.util.securityAlert.EStatus;
import com.auca.vsep.core.util.user.EGender;
import com.auca.vsep.core.util.user.EUser;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
@Tag(name = "Enum Management", description = "Endpoints for enum values such as roles, gender, locations, etc.")
public class EnumController {

    @GetMapping("/roles")
    public ResponseEntity<List<String>> getAllRoles() {
        List<String> roles = Arrays.stream(EUser.values())
                .map(Enum::name)
                .collect(Collectors.toList());
        return ResponseEntity.ok(roles);
    }

    @GetMapping("/genders")
    public ResponseEntity<List<String>> getAllGenders() {
        List<String> genders = Arrays.stream(EGender.values())
                .map(Enum::name)
                .collect(Collectors.toList());
        return ResponseEntity.ok(genders);
    }

    @GetMapping("/statuses")
    public ResponseEntity<List<String>> getAllStatuses() {
        List<String> statuses = Arrays.stream(EStatus.values())
                .map(Enum::name)
                .collect(Collectors.toList());
        return ResponseEntity.ok(statuses);
    }

    @GetMapping("/locations")
    public ResponseEntity<List<String>> getAllLocations() {
        List<String> locations = Arrays.stream(ELocation.values())
                .map(Enum::name)
                .collect(Collectors.toList());
        return ResponseEntity.ok(locations);
    }

    @GetMapping("/issue-types")
    public ResponseEntity<List<String>> getAllIssueTypes() {
        List<String> issueTypes = Arrays.stream(EIssueType.values())
                .map(Enum::name)
                .collect(Collectors.toList());
        return ResponseEntity.ok(issueTypes);
    }
}
