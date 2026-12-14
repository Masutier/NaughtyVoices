package naughtyvoices.naughty.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import naughtyvoices.naughty.models.EventModel;
import naughtyvoices.naughty.utilities.AuthorizationUtil;
import naughtyvoices.naughty.utilities.AuthorizationUtil.UserRole;


@Controller
public class EventsController {

    private final UserController userController;

    public EventsController(EventModel eventModel, UserController userController) {
        this.userController = userController;
    }


    @GetMapping("/createEvent")
    public String createEventForm(Model model,
            HttpSession session,
            RedirectAttributes redirectAttrs) {

        if (!AuthorizationUtil.hasRole(session, UserRole.ADMIN) && !AuthorizationUtil.hasRole(session, UserRole.TEACHERS)) {
            redirectAttrs.addFlashAttribute(
                "error", "You are not authorized to access this page"
            );
            return "redirect:/";
        }

        return "events/createEvent";
    }


    @PostMapping("/createEvent")
    public String createEvent(
            @RequestParam String event_name,
            @RequestParam String description,
            @RequestParam String place_name,
            @RequestParam String address,
            @RequestParam String created_by,
            @RequestParam String event_datetime,
            RedirectAttributes redirectAttributes,
            Model model) {

        if (event_name.isBlank() || description.isBlank() || place_name.isBlank()
                || address.isBlank() || event_datetime.isBlank()) {
            redirectAttributes.addFlashAttribute("error", "All fields are required");
            return "events/createEvent";
        }

        EventModel event = new EventModel();

        event.event_name = event_name;
        event.description = description;
        event.place_name = place_name;
        event.address = address;
        event.created_by = created_by;
        event.event_datetime = event_datetime;

        String result = event.registrarEvento();

        if (result != "1") {
            model.addAttribute("error", result);
            return "events/createEvent";
        }

        redirectAttributes.addFlashAttribute(
                "mensajeExito", "Registration successful");

        return "redirect:/events";
    }


    @GetMapping("/events")
    public String listAllEvents(
            @RequestParam(required = false) Integer id,
            @RequestParam(defaultValue = "") String name,
            @RequestParam(defaultValue = "") String place,
            @RequestParam(defaultValue = "") String date,
            Model model,
            HttpSession session) {

        boolean puedeBuscar = AuthorizationUtil.hasRole(session, UserRole.ADMIN)
                || AuthorizationUtil.hasRole(session, UserRole.TEACHERS);

        model.addAttribute("allEvents", puedeBuscar
                ? EventModel.filtrarEventos(id, name, place, date)
                : EventModel.listAllEvents());

        model.addAttribute("fId", id);
        model.addAttribute("fName", name);
        model.addAttribute("fPlace", place);
        model.addAttribute("fDate", date);

        return "events/eventsList";
    }


    @GetMapping("/editEvent")
    public String eventEditForm(
            @RequestParam Integer id, 
            Model model, 
            HttpSession session, 
            RedirectAttributes redirectAttrs) {

        if (!AuthorizationUtil.hasRole(session, UserRole.ADMIN) && !AuthorizationUtil.hasRole(session, UserRole.TEACHERS)) {
            redirectAttrs.addFlashAttribute(
                "error", "You are not authorized to access this page"
            );
            return "redirect:/";
        }

        EventModel event = EventModel.getEventById(id);

        if (event == null) {
            model.addAttribute("error", "Evento no encontrado");
            return "events/eventsList";
        }
        
        model.addAttribute("event", event);
        return "events/updateEvents";
    }


    @PostMapping("/updateEvent")
    public String updateEvent(
            @RequestParam Integer id,
            @RequestParam String event_name,
            @RequestParam String description,
            @RequestParam String place_name,
            @RequestParam String address,
            @RequestParam String created_by,
            @RequestParam String event_datetime,
            RedirectAttributes redirectAttrs,
            Model model) {

        EventModel event = new EventModel();

        event.id = id;
        event.event_name = event_name;
        event.description = description;
        event.place_name = place_name;
        event.address = address;
        event.event_datetime = event_datetime;
        event.created_by = created_by;

        String result = event.actualizarEvento();

        if (result.startsWith("Event Successfully Updated")) {
            redirectAttrs.addFlashAttribute("success", result);
            return "redirect:/events";
        } else {
            model.addAttribute("error", result);
            model.addAttribute("event", event);
            return "events/updateEvents";
        }
    }

}
