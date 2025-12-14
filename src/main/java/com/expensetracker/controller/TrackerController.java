package com.expensetracker.controller;

import com.dolphindoors.resource.jaxrs.JaxResponse;
import com.dolphindoors.resource.jpa.CrudApi;
import com.dolphindoors.resource.utilities.Msg;
import com.expensetracker.dto.TrackerDTO;
import com.expensetracker.entities.Project;
import com.expensetracker.entities.Tracker;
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
@Path("v1/trackers")
public class TrackerController {
    @Inject CrudApi crudApi;
    
    @POST
    public Response create(TrackerDTO dto){
        Tracker tracker = new Tracker();
        if(dto.getProjectId() == null) throw new RuntimeException("ProjectId is required");
        
        Project project = crudApi.find(Project.class, dto.getProjectId());
        tracker.setProject(project);
        tracker.setItemName(dto.getItemName());
        tracker.setTrackType(dto.getTrackType());
        tracker.setAmount(dto.getAmount());
        tracker.setDate(dto.getDate());
        Tracker t = crudApi.save(tracker);
        
        TrackerDTO proj = toDTO(t);
        return JaxResponse.created(Msg.CREATED, proj);
    }
    
    @PUT
    public Response update(TrackerDTO dto){
        Tracker tracker = new Tracker();
        if(dto.getId() == null) return JaxResponse.error(Msg.FAILED, "TrackerId is required");
        if(dto.getProjectId() == null)throw new RuntimeException("ProjectId is required");
        
        Project project = crudApi.find(Project.class, dto.getProjectId());
        tracker.setId(dto.getId());
        tracker.setProject(project);
        tracker.setItemName(dto.getItemName());
        tracker.setTrackType(dto.getTrackType());
        tracker.setAmount(dto.getAmount());
        tracker.setDate(dto.getDate());
        Tracker t = crudApi.save(tracker);
        
        TrackerDTO trackerDTO = toDTO(t);
        
        return JaxResponse.ok(Msg.SUCCESS_MESSAGE, trackerDTO);
    }
    
    @GET
    public Response getAll(){
       List<Tracker> trackers = Tracker.query(crudApi.getEm()).list();
       List<TrackerDTO> list = trackers.stream().map(this::toDTO).collect(Collectors.toList());
       return JaxResponse.ok(list);
    }
    
    @GET
    @Path("/project/{projectId}")
    public Response fetchAllByProjectId(@PathParam("projectId") String projectId){
       List<Tracker> trackers = Tracker.query(crudApi.getEm())
               .where(Tracker._projectId, projectId)
               .list();
       List<TrackerDTO> list = trackers.stream().map(this::toDTO).collect(Collectors.toList());
       return JaxResponse.ok(list);
    }
    
    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") String id){
       Tracker trackers = Tracker.query(crudApi.getEm())
               .where(Tracker._id, id)
               .execute();
       TrackerDTO dto = toDTO(trackers);
       return JaxResponse.ok(dto);
    }
    
    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") String id){
        boolean delete = crudApi.deleteById(Tracker.class, id);
        if(delete)
            return JaxResponse.ok(Msg.DELETE_MESSAGE,delete);
        return JaxResponse.ok("Could not delete tracker",delete);
    }
    
    private TrackerDTO toDTO(Tracker tracker){
        TrackerDTO dto = new TrackerDTO();
        dto.setId(tracker.getId());
        dto.setItemName(tracker.getItemName());
        dto.setProject(tracker.getProject().getProjectName());
        dto.setProjectId(tracker.getProject().getId());
        dto.setAmount(tracker.getAmount());
        dto.setTrackType(tracker.getTrackType());
        dto.setDate(tracker.getDate());
        return dto;
    }
}
