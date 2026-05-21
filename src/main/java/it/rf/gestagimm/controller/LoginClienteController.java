package it.rf.gestagimm.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.service.ClienteService;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/login")
public class LoginClienteController {

	@Autowired
	private ClienteService cliServ;

	@GetMapping("/loginCliente")
	public String vaiLoginCliente() {

		return "loginCliente";
	}

	@PostMapping("/loginCliente")
	public String loginCliente(@RequestParam String userCliente, String passwordCliente, RedirectAttributes rd, HttpSession session) {

		Optional<Cliente> cli = this.cliServ.loginCliente(userCliente, passwordCliente);

		if(cli.isEmpty()) {
			rd.addFlashAttribute("messaggio", "Username o password errate");
			return "redirect:/login/loginCliente";
		}

		session.setAttribute("clienteLoggato", cli.get());
		return "redirect:/login/homeCliente";
	}

	@PostMapping("/logoutCliente")
	public String logoutCliente(HttpSession session) {

		session.invalidate();

		return "redirect:/login/loginCliente";
	}

	@GetMapping("/homeCliente")
	public String vaiHomeCliente(HttpSession session, Model m) {

		Cliente cli = (Cliente) session.getAttribute("clienteLoggato");

		if(cli == null) {
			return "redirect:/login/loginCliente";
		}

		m.addAttribute("cliente", cli);

		return "homeCliente";
	}
}