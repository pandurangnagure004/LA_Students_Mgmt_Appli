package in.Newgen.LA_Students_Mgmt_Appli.Repository;

import in.Newgen.LA_Students_Mgmt_Appli.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
                  extends JpaRepository<Student,Integer> {
}
