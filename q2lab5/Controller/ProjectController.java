package com.example.q2lab5.Controller;

import com.example.q2lab5.ApiRespond.ApiRespond;
import com.example.q2lab5.Model.Project;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController
{
    ArrayList<Project> projects = new ArrayList<>();
    @GetMapping("/get")
    public ArrayList<Project> getProjects(){
        return projects;
    }
    @PostMapping("/add")
    public ApiRespond addProject(@RequestBody Project project){
        projects.add(project);
        return new ApiRespond("added successfully");
    }
    @PutMapping("/update/{id}")
    public ApiRespond updateProject (@PathVariable String id , @RequestBody Project project){
        for (int i = 0; i < projects.size(); i++) {
            if(projects.get(i).getID().equals(id)){
                projects.set(i,project);
                return new ApiRespond("updated successfully");
            }
        }return new ApiRespond("Did not update successfully");
    }
    @DeleteMapping("/delete/{id}")
    public ApiRespond deleteProject(@PathVariable String id ){
        for (Project p :projects) {
            if(p.getID().equals(id)){
                 projects.remove(p);
                return new ApiRespond("deleted successfully");
            }
        }return new ApiRespond("Did not delete successfully");
    }
    @PutMapping("change-status/{id}")
    public ApiRespond changeProjectStatus(@PathVariable String id){
        for (Project p :projects) {
            if(p.getID().equals(id)){
                p.setStatus(!(p.isStatus()));
                return new ApiRespond("Status changed successfully");
            }
        }return new ApiRespond("Status Did not change successfully");
    }
    @GetMapping("search-title/{title}")
    public Project searchTitle(@PathVariable String title){
        for (Project p :projects){
            if(p.getTitle().equalsIgnoreCase(title)){
                return p;
            }
        }return null;
    }
    @GetMapping("company-projects/{company}")
    public ArrayList<Project> companyProjects (@PathVariable String company){
        ArrayList<Project> companyProject = new ArrayList<>();
        for (Project p :projects){
            if (p.getCompanyName().equalsIgnoreCase(company)){
                companyProject.add(p);
            }
        }return companyProject;
    }

}
