package in.Newgen.LA_Students_Mgmt_Appli.Service;

import in.Newgen.LA_Students_Mgmt_Appli.Entity.Student;

import java.util.List;

public interface StudentService {

    public boolean saveStudent(Student s);
    public List<Student> getAllStudents();
    public void deleteRecord(Integer id);
}
