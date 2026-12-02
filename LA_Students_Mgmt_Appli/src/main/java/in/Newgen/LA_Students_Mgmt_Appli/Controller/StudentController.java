package in.Newgen.LA_Students_Mgmt_Appli.Controller;

import in.Newgen.LA_Students_Mgmt_Appli.Entity.Student;
import in.Newgen.LA_Students_Mgmt_Appli.Service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Controller
public class StudentController {

    private StudentService service;
    public StudentController(StudentService service){
        this.service=service;
    }


    //method to display empty form or main form
    @GetMapping("/")
    public ModelAndView index(){
        ModelAndView mav =new ModelAndView();
        mav.setViewName("index");
        return mav;
    }

    //method to save student from the data
    @GetMapping ("/saveStudent")
    public  ModelAndView handleSubmitBtn(Student s){
        ModelAndView mav =new ModelAndView();
        boolean isSaved   = service.saveStudent(s);

       if (isSaved){
            mav.addObject("msg","Student Successfully saved ");
       }else {
          mav.addObject("msg","Student Failed to Save");
       }
       mav.setViewName("index");
        return mav;
    }


    //method to get all student from data
    @GetMapping("/getData")
    public ModelAndView  getAllStudent(){
        List<Student> stuList=  service.getAllStudents();
        ModelAndView mav=new ModelAndView();
        mav.addObject("Student",stuList);
        mav.setViewName("data");
        return mav;
    }

    @GetMapping("/delete")
    public  ModelAndView deleteRecord(@RequestParam("id") Integer id){  //@RequestParam("sid") -- to check request from the ui
        service.deleteRecord(id);
        List<Student> stuList=  service.getAllStudents();
        ModelAndView mav=new ModelAndView();
        mav.addObject("Student",stuList);
        mav.addObject("msg","Record deleted successfully");
        mav.setViewName("data");
        return mav;
    }
}
