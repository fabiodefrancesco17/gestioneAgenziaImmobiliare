package it.rf.gestagimm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.service.OperatoreService;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/login")
public class LoginOperatoreController {

	@Autowired
	private OperatoreService opeServ;

	@GetMapping("/scegliLogin")
	public String vaiScegliLogin() {

		return "scegliLogin";
	}

	@GetMapping("/loginOperatore")
	public String vaiLoginOperatore() {

		return "loginOperatore";
	}

	@PostMapping("/logoutOperatore")
	public String logoutOperatore(HttpSession session) {

		session.invalidate();

		return "redirect:/login/loginOperatore";
	}

	@PostMapping("/loginOperatore")
	public String loginOperatore(@RequestParam String usernameOperatore,
										   String passwordOperatore, 
										   HttpSession session, 
										   RedirectAttributes rd) {

		try {
			Operatore ope = this.opeServ.loginOperatore(usernameOperatore, passwordOperatore);
			session.setAttribute("operatoreLoggato", ope);
			return "redirect:/login/home";
		}catch(Exception e) {
			rd.addFlashAttribute("messaggio", e.getMessage());
			return "redirect:/login/loginOperatore";
		}
	}

	@GetMapping("/home")
	public String vaiHome(HttpSession session) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		return "home";
	}
}