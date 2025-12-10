package com.civicpulse.repo;
import com.civicpulse.model.Complaint;
import com.civicpulse.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findByUser(User user);
    List<Complaint> findByAssignedOfficer(User officer);
}
