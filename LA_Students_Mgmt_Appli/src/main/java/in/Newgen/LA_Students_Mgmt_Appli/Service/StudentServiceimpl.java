package in.Newgen.LA_Students_Mgmt_Appli.Service;

import in.Newgen.LA_Students_Mgmt_Appli.Entity.Student;
import in.Newgen.LA_Students_Mgmt_Appli.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service  //we use @Service to show this class is "spring-bean"
public class StudentServiceimpl implements StudentService{


    // This is A "Constructor Injection"
    private StudentRepository repo;
    private EmailService emailService;
    public StudentServiceimpl(StudentRepository repo,EmailService emailService)
    {
         this.repo=repo;
         this.emailService=emailService;
    }


    @Override
    public boolean saveStudent(Student s) {                     //TODO auto-generated method stub
        Student savedStudent=repo.save(s);
        String subject="Student Registration";
        String body="<h1>Your account has been created successfully<h1><br><h2> Welcome to NewGen</h2>";

        emailService.sendEmail1(subject,body,s.getEamil());
        return savedStudent.getId()!=null;  //Here check record is saved or not if value true thrn saved if not then false
    }

    @Override
    public void deleteRecord(Integer id) {
        repo.deleteById(id);
    }

    @Override
    public List<Student> getAllStudents() { //TODO auto-generated method stub
       // List<Student> findAll= repo.findAll(); //insted of writing code this type
       // return findAll; //This is code

       return repo.findAll();   //we can write code in this type
    }


}

