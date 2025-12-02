package gm.contacts.controllers;

import gm.contacts.model.Contact;
import gm.contacts.services.ContactService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ContactController {

    private static final Logger logger = LoggerFactory.getLogger(ContactController.class);

    @Autowired
    ContactService contactService;

    @GetMapping("/")
    public String Initialize(ModelMap model) {
        List<Contact> contacts = contactService.listContacts();
        contacts.forEach((contact) -> logger.info(contact.toString()));
        model.put("contacts", contacts);
        return "index";
    }

    @GetMapping("/addContact")
    public String showAddContact() {
        return "addContact";
    }

    @PostMapping("/addContact")
    public String AddNewContact(@ModelAttribute("contactForm") Contact contact) {
        logger.info("Contacto a agregar: " + contact);
        contactService.saveContact(contact);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String showEdit(@PathVariable(value="id") int idContact, ModelMap model) {
        Contact contact = contactService.findContactById(idContact);
        model.put("editContact", contact);
        return "editContact";
    }

    @PostMapping("/edit")
    public String editContact(@ModelAttribute("editContact") Contact contact) {
        contactService.saveContact(contact);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteContact(@PathVariable(value="id") int idContact)
    {
        Contact contact = contactService.findContactById(idContact);
        contactService.deleteContact(contact);
        return "redirect:/";
    }
}
