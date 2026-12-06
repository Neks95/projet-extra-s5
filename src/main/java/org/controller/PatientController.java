package org.controller;

import main.java.core.ModelAndView;
import main.java.itu.annotation.*;
import org.model.Patient;
import org.service.PatientService;
import org.springframework.context.ApplicationContext;
import org.model.GroupeSanguin;
import org.model.Patient;
import org.service.GroupeSanguinService;
import org.utils.RabbitMqPublisher;

import java.time.LocalDate;

import java.util.List;

@Controller
public class PatientController {

    @UrlMapping(url = "/patients")
    public ModelAndView liste(ApplicationContext ctx) {
        PatientService service = ctx.getBean(PatientService.class);
        List<Patient> patients = service.findAll();

        ModelAndView mv = new ModelAndView();
        mv.setNomPage("patients");
        mv.addAttribue("patients", patients);
        return mv;
    }

    @UrlMapping(url = "/api/patients/qrcode")
    @ApiRest
    public Object apiUpdateQrcode(int id, String qrcodeUrl, ApplicationContext ctx) {
        PatientService service = ctx.getBean(PatientService.class);
        return service.updateQrcode(id, qrcodeUrl);
    }

    @UrlMapping(url = "/api/patients/fiche")
    @ApiRest
    public Object apiFiche(int id, ApplicationContext ctx) {
        PatientService service = ctx.getBean(PatientService.class);
        return service.findById(id);
    }


    @UrlMapping(url = "/api/patients")
    @ApiRest
    public Object apiListe(ApplicationContext ctx) {
        PatientService service = ctx.getBean(PatientService.class);
        return service.findAll();
    }

    @UrlMapping(url = "/patients/nouveau")
    public ModelAndView formulaire(ApplicationContext ctx) {
        GroupeSanguinService groupeService = ctx.getBean(GroupeSanguinService.class);

        ModelAndView mv = new ModelAndView();
        mv.setNomPage("patient-form");
        mv.addAttribue("groupes", groupeService.findAll());
        return mv;
    }

    @UrlMapping(url = "/patients/ajouter")
    public ModelAndView ajouter(String nom, String prenom, String dateNaissance, String sexe,
                                String telephone, String email, String adresse,
                                int idGroupeSanguin, ApplicationContext ctx) {
        PatientService service = ctx.getBean(PatientService.class);
        GroupeSanguinService groupeService = ctx.getBean(GroupeSanguinService.class);

        Patient p = new Patient();
        p.setNom(nom);
        p.setPrenom(prenom);
        p.setDateNaissance(LocalDate.parse(dateNaissance));
        p.setSexe(sexe);
        p.setTelephone(telephone);
        p.setEmail(email);
        p.setAdresse(adresse);
        p.setHasQrcode(false);
        p.setGroupeSanguin(groupeService.findById(idGroupeSanguin));
        service.save(p);
        RabbitMqPublisher.publierIdPatient(p.getIdPatient());

        return new ModelAndView("redirect");
    }
}