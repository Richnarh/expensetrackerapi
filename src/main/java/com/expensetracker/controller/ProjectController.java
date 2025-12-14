package com.expensetracker.controller;

import com.dolphindoors.resource.jaxrs.JaxResponse;
import com.dolphindoors.resource.jpa.CrudApi;
import com.dolphindoors.resource.utilities.Msg;
import com.expensetracker.dto.ProjectDTO;
import com.expensetracker.entities.Project;
import java.util.List;
import java.util.stream.Collectors;
import javax.inject.Inject;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.core.Response;

/**
 *
 * @author 
 */
@Path("v1/projects")
public class ProjectController {
    @Inject CrudApi crudApi;
    
    @POST
    public Response create(ProjectDTO dto){
        Project project = new Project();
        project.setProjectName(dto.getProjectName());
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());
        project.setCapitalInvestment(dto.getCapitalInvestment());
        Project p = crudApi.save(project);
        
        ProjectDTO proj = toDTO(p);
        
        return JaxResponse.created(Msg.CREATED, proj);
    }
    
    @PUT
    public Response update(ProjectDTO dto){
        Project project = new Project();
        if(dto.getId() == null) return JaxResponse.error(Msg.FAILED, "ProjectId is required");
            
        project.setId(dto.getId());
        project.setProjectName(dto.getProjectName());
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());
        project.setCapitalInvestment(dto.getCapitalInvestment());
        Project p = crudApi.save(project);
        
        ProjectDTO d = new ProjectDTO();
        d.setId(project.getId());
        p.setProjectName(project.getProjectName());
        p.setStartDate(project.getStartDate());
        p.setEndDate(project.getEndDate());
        p.setCapitalInvestment(project.getCapitalInvestment());
        
        return JaxResponse.ok(Msg.SUCCESS_MESSAGE, p);
    }
    
    @GET
    public Response getAll(){
       List<Project> projects = Project.query(crudApi.getEm()).list();
       List<ProjectDTO> list = projects.stream().map(this::toDTO).collect(Collectors.toList());
       return JaxResponse.ok(list);
    }
    
    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") String id){
       Project projects = Project.query(crudApi.getEm())
               .where(Project._id, id)
               .execute();
       ProjectDTO dto = toDTO(projects);
       return JaxResponse.ok(dto);
    }
    
    
    @GET
    @Path("/name/{projectName}")
    public Response projectExist(@PathParam("projectName") String projectName){
       Project project = Project.query(crudApi.getEm())
               .where(Project._projectName, projectName)
               .execute();
       return JaxResponse.ok(project != null);
    }
    
    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") String id){
        boolean delete = crudApi.deleteById(Project.class, id);
        if(delete)
            return JaxResponse.ok(Msg.DELETE_MESSAGE,delete);
        return JaxResponse.ok("Could not delete project",delete);
    }
    
    private ProjectDTO toDTO(Project project){
        ProjectDTO p = new ProjectDTO();
        p.setId(project.getId());
        p.setProjectName(project.getProjectName());
        p.setStartDate(project.getStartDate());
        p.setEndDate(project.getEndDate());
        p.setCapitalInvestment(project.getCapitalInvestment());
        return p;
    }
}
