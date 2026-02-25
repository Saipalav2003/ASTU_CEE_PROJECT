package com.example.SaiPracticeSTS.controller;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.SaiPracticeSTS.Entity.StdRegisterEntity;
import com.example.SaiPracticeSTS.Entity.WebMasterEntity;
import com.example.SaiPracticeSTS.Repository.StdRegisterRepository;
import com.example.SaiPracticeSTS.Repository.WebMasterRepository;
import com.example.SaiPracticeSTS.Service.StdRegisterService;
import com.example.SaiPracticeSTS.Service.WebMasterService;

import org.springframework.ui.Model;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class StudentController {

	@Autowired
	private WebMasterService webMasterService;

	@Autowired
	private WebMasterRepository webMasterRepository;

	private String generatedOtp;

	@GetMapping("/")
	public String home() {
		return "index";
	}

	@GetMapping("/apply")
	public String openApplicationForm(HttpSession session, Model model) {

		// login check
		StdRegisterEntity user = (StdRegisterEntity) session.getAttribute("loggedUser");

		if (user == null) {
			return "redirect:/login";
		}

		model.addAttribute("applicationNo", user.getApplicationNo());
		model.addAttribute("email", user.getEmail());
		model.addAttribute("mobile", user.getMobile());

		Boolean registrationDone = (Boolean) session.getAttribute("registrationDone");
		model.addAttribute("registrationDone", registrationDone);

		model.addAttribute("loginDone", true);

		return "application_form"; // 👈 application_form.html
	}

	@PostMapping("/submitForm")
	public String submitForm(@RequestParam WebMasterEntity student) {
		webMasterService.saveApplication(student);
		return "success";
	}

	@GetMapping("/about")
	public String about() {
		return "About";
	}

	@GetMapping("/contact")
	public String contact() {
		return "Contact";
	}

	@GetMapping("/register")
	public String register() {
		return "RegistrationForm";
	}

	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}

	@GetMapping("/forgot_password")
	public String forgotPasswordPage() {
		return "forgot_password";
	}

	@GetMapping("/edit")
	public String openEditForm(HttpSession session, Model model) {

		StdRegisterEntity user = (StdRegisterEntity) session.getAttribute("loggedUser");

		if (user == null) {
			return "redirect:/login";
		}

		// fetch existing application
		WebMasterEntity webMaster = webMasterService.getApplicationByUser(user);

		if (webMaster == null) {
			// safety: user tries edit without filling form
			return "redirect:/application_form";
		}

		model.addAttribute("webMaster", webMaster);
		model.addAttribute("applicationNo", user.getApplicationNo());
		model.addAttribute("email", user.getEmail());
		model.addAttribute("mobile", user.getMobile());

		model.addAttribute("registrationDone", true);
		model.addAttribute("loginDone", true);
		model.addAttribute("applicationDone", true);
		model.addAttribute("editActive", true);

		return "edit_form"; // correct view
	}

	@GetMapping("/welcome")
	public String welcomePage(HttpSession session, Model model) {

		StdRegisterEntity user = (StdRegisterEntity) session.getAttribute("loggedUser");

		if (user == null) {
			return "redirect:/login";
		}

		// THIS IS IMPORTANT PART
		model.addAttribute("applicationNo", user.getApplicationNo());
		model.addAttribute("email", user.getEmail());
		model.addAttribute("mobile", user.getMobile());

		model.addAttribute("registrationDone", true);

		// for Thymeleaf
		model.addAttribute("registrationDone", session.getAttribute("registrationDone"));

		return "welcome";
	}

	@GetMapping("/payment")
	public String paymentPage() {
		return "onlinePayment";
	}

	// SEND OTP
	@PostMapping("/send-otp")
	@ResponseBody
	public ResponseEntity<String> sendOtp(@RequestParam String email, @RequestParam String mobile) {

		// Email already registered
		if (stdRegisterRepository.existsByEmail(email)) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Email ID already registered");
		}

		// Mobile already registered
		if (stdRegisterRepository.existsByMobile(mobile)) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Mobile number already registered");
		}

		// Generate OTP
		String otp = String.valueOf((int) (Math.random() * 900000) + 100000);
		System.out.println("OTP = " + otp);

		return ResponseEntity.ok("OTP sent successfully");
	}

	@GetMapping("/report")
	public String showReport(Model model, HttpSession session) {

		StdRegisterEntity student = (StdRegisterEntity) session.getAttribute("loggedUser");

		if (student == null) {
			return "redirect:/login";
		}

		WebMasterEntity webMaster = webMasterService.getApplicationByUser(student);

		model.addAttribute("webMaster", webMaster);

		return "application-report";
	}

	@PostMapping("/send-forgot-otp")
	public String sendForgotOtp(@RequestParam String mobile) {

		generatedOtp = String.valueOf((int) (Math.random() * 900000) + 100000);

		System.out.println("Forgot OTP for " + mobile + " = " + generatedOtp);

		return "reset_password";
	}

	@PostMapping("/reset_password")
	public String resetPassword(@RequestParam String otp, @RequestParam String newPassword,
			@RequestParam String confirmPassword) {

		if (!otp.equals(generatedOtp)) {
			return "reset_password"; // wrong OTP
		}

		if (!newPassword.equals(confirmPassword)) {
			return "reset_password"; // password mismatch
		}

		// studentService.updatePasswordByMobile(mobile, newPassword);

		return "redirect:/login";
	}

	@Autowired
	private StdRegisterService stdRegisterService;

	@Autowired
	private StdRegisterRepository stdRegisterRepository;

	@PostMapping("/register")
	public String processRegister(@ModelAttribute StdRegisterEntity std, @RequestParam String confirmPassword,
			RedirectAttributes redirectAttributes) {

		System.out.println(std.getEmail());
		System.out.println(std.getMobile());
		System.out.println(std.getPassword());

		// STEP 1: Email duplicate check
		if (stdRegisterRepository.existsByEmail(std.getEmail())) {
			redirectAttributes.addFlashAttribute("errorMessage", "This Email ID is already registered. Please login.");
			return "redirect:/register";
		}

		// STEP 2: Mobile duplicate check
		if (stdRegisterRepository.existsByMobile(std.getMobile())) {
			redirectAttributes.addFlashAttribute("errorMessage",
					"This Mobile Number is already registered. Please login.");
			return "redirect:/register";
		}

		// STEP 3: Password match check
		if (!std.getPassword().equals(confirmPassword)) {
			redirectAttributes.addFlashAttribute("errorMessage", "Password and Confirm Password do not match.");
			return "redirect:/register";
		}

		// STEP 4: Save student
		stdRegisterService.registerStudent(std);

		redirectAttributes.addFlashAttribute("registrationDone", true);
		return "redirect:/login";
	}

	private String registerOtp;

	@PostMapping("/send-register-otp")
	@ResponseBody
	public String sendRegisterOtp(@RequestParam String mobile) {

		registerOtp = String.valueOf((int) (Math.random() * 900000) + 100000);

		System.out.println("Register OTP for " + mobile + " = " + registerOtp);

		return "OTP Sent";
	}

	@PostMapping("/verify-register-otp")
	@ResponseBody
	public String verifyRegisterOtp(@RequestParam String otp) {

		if (otp.equals(registerOtp)) {
			return "OTP VERIFIED";
		}
		return "OTP VERIFIED";
	}

	@PostMapping("/login")
	public String processLogin(@RequestParam String username, @RequestParam String password, HttpSession session,
			Model model) {

		StdRegisterEntity student = stdRegisterService.login(username, password);

		if (student == null) {
			model.addAttribute("error", "Invalid username or password");
			return "login"; // invalid login
		}

		// optional: login success message
		session.setAttribute("loginSuccess", true);

		// In session user store
		session.setAttribute("loggedUser", student);

		session.setAttribute("registrationDone", true);

		// SUCCESS → welcome page
		return "redirect:/welcome";
	}

	@GetMapping("/application_form")
	public String applicationForm(HttpSession session, Model model) {

		StdRegisterEntity student = (StdRegisterEntity) session.getAttribute("loggedUser");

		if (student == null) {
			return "redirect:/login";
		}

		// check if application already exists
		WebMasterEntity webMaster = webMasterService.getApplicationByUser(student);

		if (webMaster == null) {
			webMaster = new WebMasterEntity();
			webMaster.setStdRegister(student);
		}

		model.addAttribute("webMaster", webMaster);

		model.addAttribute("applicationNo", student.getApplicationNo());
		model.addAttribute("email", student.getEmail());
		model.addAttribute("mobile", student.getMobile());

		Boolean registrationDone = (Boolean) session.getAttribute("registrationDone");
		model.addAttribute("registrationDone", registrationDone);

		model.addAttribute("loginDone", true);

		return "application_form";
	}

	@PostMapping("/save-application")
	public String saveApplication(

			@RequestParam Long applicationNo, @RequestParam String cname, @RequestParam String fathername,
			@RequestParam String mothername, @RequestParam String dob, @RequestParam String age,
			@RequestParam String gender, @RequestParam String per_resident, @RequestParam String addressLine1,
			@RequestParam String addressLine2, @RequestParam String addressLine3, @RequestParam String pincode,
			@RequestParam String city, @RequestParam String district, @RequestParam String state,
			@RequestParam String nationality, @RequestParam String STD_code, @RequestParam String telephone_no,
			@RequestParam String mobile, @RequestParam String email, @RequestParam String category,
			@RequestParam String ews, @RequestParam(required = false) String[] obc_sub_category,
			@RequestParam(required = false) String[] cge_quota, @RequestParam String specialization_pref1,
			@RequestParam String specialization_pref2, @RequestParam String specialization_pref3,
			@RequestParam String specialization_pref4, @RequestParam String specialization_pref5,
			@RequestParam String diploma_holder_scte, @RequestParam String degree, @RequestParam String ahsec,
			@RequestParam String hslc_institute, @RequestParam String hslc_board, @RequestParam String hslc_subject,
			@RequestParam String hslc_passing_year, @RequestParam String hslc_marks_obtained,
			@RequestParam String hslc_max_marks, @RequestParam String hslc_percentage,
			@RequestParam String hs_institute, @RequestParam String hs_board, @RequestParam String hs_subjects,
			@RequestParam String hs_passing_year, @RequestParam String hs_marks_obtained,
			@RequestParam String hs_max_marks, @RequestParam String hs_percentage, @RequestParam String hs_subject,
			@RequestParam String jeeHolder, @RequestParam String jeeRank, @RequestParam String jeeScore,
			@RequestParam String jeeAppNo, @RequestParam String ceeHolder, @RequestParam String ceeRank,
			@RequestParam String ceeScore, @RequestParam String ceeAppNo,
			@RequestParam(required = false) MultipartFile photo,
			@RequestParam(required = false) MultipartFile signature, @RequestParam String declaration,
			HttpSession session) {

		StdRegisterEntity user = (StdRegisterEntity) session.getAttribute("loggedUser");

		if (user == null) {
			return "redirect:/login";
		}

		System.out.println("===== APPLICATION DATA =====");
		System.out.println("Application No   : " + applicationNo);
		System.out.println("Candidate Name   : " + cname);
		System.out.println("Father Name : " + fathername);
		System.out.println("Mother Name    : " + mothername);
		System.out.println("DOB    : " + dob);
		System.out.println("Age    : " + age);
		System.out.println("Gender    : " + gender);
		System.out.println("Permanent Resident    : " + per_resident);
		System.out.println("AddressLine1    : " + addressLine1);
		System.out.println("AddressLine2    : " + addressLine2);
		System.out.println("AddressLine3    : " + addressLine3);
		System.out.println("Pin Code    : " + pincode);
		System.out.println("City    : " + city);
		System.out.println("District    : " + district);
		System.out.println("State    : " + state);
		System.out.println("Nationality    : " + nationality);
		System.out.println("STD_code    : " + STD_code);
		System.out.println("Telephone_No    : " + telephone_no);
		System.out.println("Mobile    : " + mobile);
		System.out.println("Email    : " + email);
		System.out.println("Category    : " + category);
		System.out.println("EWS    : " + ews);
		System.out.println("Obc_Sub_Category    : " + obc_sub_category);
		System.out.println("CGE_Quota    : " + cge_quota);
		System.out.println("Specialization_Pref1    : " + specialization_pref1);
		System.out.println("Specialization_Pref2    : " + specialization_pref2);
		System.out.println("Specialization_Pref3    : " + specialization_pref3);
		System.out.println("Specialization_Pref4    : " + specialization_pref4);
		System.out.println("Specialization_Pref5    : " + specialization_pref5);
		System.out.println("Diploma_Holder_SCTE    : " + diploma_holder_scte);
		System.out.println("Degree    : " + degree);
		System.out.println("AHSEC    : " + ahsec);
		System.out.println("Hslc_Institute    : " + hslc_institute);
		System.out.println("Hslc_Board    : " + hslc_board);
		System.out.println("Hslc_Subject    : " + hslc_subject);
		System.out.println("Hslc_Passing_Year    : " + hslc_passing_year);
		System.out.println("Hslc_Marks_Obtained    : " + hslc_marks_obtained);
		System.out.println("Hslc_Max_Marks    : " + hslc_max_marks);
		System.out.println("Hslc_Percentage    : " + hslc_percentage);
		System.out.println("Hs_Institute    : " + hs_institute);
		System.out.println("Hs_Board    : " + hs_board);
		System.out.println("Hs_Subjects    : " + hs_subjects);
		System.out.println("Hs_Passing_Year    : " + hs_passing_year);
		System.out.println("Hs_Marks_Obtained    : " + hs_marks_obtained);
		System.out.println("Hs_Max_Marks    : " + hs_max_marks);
		System.out.println("Hs_Percentage    : " + hs_percentage);
		System.out.println("Hs_Subject    : " + hs_subject);
		System.out.println("JEE Holder    : " + jeeHolder);
		System.out.println("JEE Rank    : " + jeeRank);
		System.out.println("JEE Score    : " + jeeScore);
		System.out.println("JEE AppNo    : " + jeeAppNo);
		System.out.println("CEE Holder    : " + ceeHolder);
		System.out.println("CEE Rank    : " + ceeRank);
		System.out.println("CEE Score    : " + ceeScore);
		System.out.println("CEE AppNo    : " + ceeAppNo);
		System.out.println("Photo    : " + photo);
		System.out.println("Signature    : " + signature);
		System.out.println("Declaration    : " + declaration);

		WebMasterEntity webMaster = new WebMasterEntity();

		webMaster.setStdRegister(user);
		webMaster.setApplicationNo(applicationNo);
		webMaster.setCname(cname);
		webMaster.setFathername(fathername);
		webMaster.setMothername(mothername);
		webMaster.setDob(dob);
		webMaster.setAge(age);
		webMaster.setGender(gender);
		webMaster.setPer_resident(per_resident);
		webMaster.setAddressLine1(addressLine1);
		webMaster.setAddressLine2(addressLine2);
		webMaster.setAddressLine3(addressLine3);
		webMaster.setPincode(pincode);
		webMaster.setCity(city);
		webMaster.setDistrict(district);
		webMaster.setState(state);
		webMaster.setNationality(nationality);
		webMaster.setSTD_code(STD_code);
		webMaster.setTelephone_no(telephone_no);
		webMaster.setMobile(mobile);
		webMaster.setEmail(email);
		webMaster.setCategory(category);
		if (obc_sub_category != null) {
			webMaster.setObc_sub_category(String.join(",", obc_sub_category));
		}
		if (cge_quota != null) {
			webMaster.setCge_quota(String.join(",", cge_quota));
		}
		webMaster.setEws(ews);
		webMaster.setSpecialization_pref1(specialization_pref1);
		webMaster.setSpecialization_pref2(specialization_pref2);
		webMaster.setSpecialization_pref3(specialization_pref3);
		webMaster.setSpecialization_pref4(specialization_pref4);
		webMaster.setSpecialization_pref5(specialization_pref5);
		webMaster.setDiploma_holder_scte(diploma_holder_scte);
		webMaster.setDegree(degree);
		webMaster.setAhsec(ahsec);
		webMaster.setHslc_institute(hslc_institute);
		webMaster.setHslc_board(hslc_board);
		webMaster.setHslc_subject(hslc_subject);
		webMaster.setHslc_passing_year(hslc_passing_year);
		webMaster.setHslc_marks_obtained(hslc_marks_obtained);
		webMaster.setHslc_max_marks(hslc_max_marks);
		webMaster.setHslc_percentage(hslc_percentage);
		webMaster.setHs_institute(hs_institute);
		webMaster.setHs_board(hs_board);
		webMaster.setHs_subjects(hs_subjects);
		webMaster.setHs_passing_year(hs_passing_year);
		webMaster.setHs_marks_obtained(hs_marks_obtained);
		webMaster.setHs_max_marks(hs_max_marks);
		webMaster.setHs_percentage(hs_percentage);
		webMaster.setHs_subject(hs_subject);
		webMaster.setJeeHolder(jeeHolder);
		webMaster.setJeeRank(jeeRank);
		webMaster.setJeeScore(jeeScore);
		webMaster.setJeeAppNo(jeeAppNo);
		webMaster.setCeeHolder(ceeHolder);
		webMaster.setCeeRank(ceeRank);
		webMaster.setCeeScore(ceeScore);
		webMaster.setCeeAppNo(ceeAppNo);
		webMaster.setDeclaration(declaration);

		if (photo != null && !photo.isEmpty()) {
			try {
				String photoName = System.currentTimeMillis() + "_" + photo.getOriginalFilename();
				String photoDir = "uploads/photos/";

				File dir = new File(photoDir);
				if (!dir.exists())
					dir.mkdirs();

				photo.transferTo(new File(photoDir + photoName));
				webMaster.setPhoto(photoName);

			} catch (IOException e) {
				e.printStackTrace();
			}
		}

		if (obc_sub_category != null) {
			webMaster.setObc_sub_category(String.join(",", obc_sub_category));
			System.out.println("OBC Sub Cat : " + String.join(",", obc_sub_category));
		}

		if (cge_quota != null) {
			webMaster.setCge_quota(String.join(",", cge_quota));
			System.out.println("CGE Quota   : " + String.join(",", cge_quota));
		}

		webMaster.setApplication_date(LocalDateTime.now());
		webMaster.setUpdate_date(LocalDateTime.now());
		webMaster.setStatus(0);

		webMasterService.saveApplication(webMaster);

		System.out.println(" Saved in DB successfully");

		return "redirect:/edit";
	}

	/*
	 * @PostMapping("/update") public String updateApplication(
	 * 
	 * @RequestParam Long applicationNo, @RequestParam String cname, @RequestParam
	 * String fathername,
	 * 
	 * @RequestParam String mothername, @RequestParam String dob, @RequestParam
	 * String age,
	 * 
	 * @RequestParam String gender, @RequestParam String per_resident, @RequestParam
	 * String addressLine1,
	 * 
	 * @RequestParam String addressLine2, @RequestParam String
	 * addressLine3, @RequestParam String pincode,
	 * 
	 * @RequestParam String city, @RequestParam String district, @RequestParam
	 * String state,
	 * 
	 * @RequestParam String nationality, @RequestParam String
	 * STD_code, @RequestParam String telephone_no,
	 * 
	 * @RequestParam String mobile, @RequestParam String email, @RequestParam String
	 * category,
	 * 
	 * @RequestParam String ews, @RequestParam(required = false) String[]
	 * obc_sub_category,
	 * 
	 * @RequestParam(required = false) String[] cge_quota, @RequestParam String
	 * specialization_pref1,
	 * 
	 * @RequestParam String specialization_pref2, @RequestParam String
	 * specialization_pref3,
	 * 
	 * @RequestParam String specialization_pref4, @RequestParam String
	 * specialization_pref5,
	 * 
	 * @RequestParam String diploma_holder_scte, @RequestParam String
	 * degree, @RequestParam String ahsec,
	 * 
	 * @RequestParam String hslc_institute, @RequestParam String
	 * hslc_board, @RequestParam String hslc_subject,
	 * 
	 * @RequestParam String hslc_passing_year, @RequestParam String
	 * hslc_marks_obtained,
	 * 
	 * @RequestParam String hslc_max_marks, @RequestParam String hslc_percentage,
	 * 
	 * @RequestParam String hs_institute, @RequestParam String
	 * hs_board, @RequestParam String hs_subjects,
	 * 
	 * @RequestParam String hs_passing_year, @RequestParam String hs_marks_obtained,
	 * 
	 * @RequestParam String hs_max_marks, @RequestParam String
	 * hs_percentage, @RequestParam String hs_subject,
	 * 
	 * @RequestParam String jeeHolder, @RequestParam String jeeRank, @RequestParam
	 * String jeeScore,
	 * 
	 * @RequestParam String jeeAppNo, @RequestParam String ceeHolder, @RequestParam
	 * String ceeRank,
	 * 
	 * @RequestParam String ceeScore, @RequestParam String ceeAppNo,
	 * 
	 * @RequestParam(required = false) MultipartFile photo,
	 * 
	 * @RequestParam(required = false) MultipartFile signature, @RequestParam String
	 * declaration, HttpSession session) throws IOException {
	 * 
	 * StdRegisterEntity user = (StdRegisterEntity)
	 * session.getAttribute("loggedUser");
	 * 
	 * if (user == null) { return "redirect:/login"; }
	 * 
	 * WebMasterEntity webMaster = new WebMasterEntity();
	 * 
	 * System.out.println("===== APPLICATION DATA =====");
	 * System.out.println("Application No   : " + applicationNo);
	 * System.out.println("Candidate Name   : " + cname);
	 * System.out.println("Father Name : " + fathername);
	 * System.out.println("Mother Name    : " + mothername);
	 * System.out.println("DOB    : " + dob); System.out.println("Age    : " + age);
	 * System.out.println("Gender    : " + gender);
	 * System.out.println("Permanent Resident    : " + per_resident);
	 * System.out.println("AddressLine1    : " + addressLine1);
	 * System.out.println("AddressLine2    : " + addressLine2);
	 * System.out.println("AddressLine3    : " + addressLine3);
	 * System.out.println("Pin Code    : " + pincode);
	 * System.out.println("City    : " + city); System.out.println("District    : "
	 * + district); System.out.println("State    : " + state);
	 * System.out.println("Nationality    : " + nationality);
	 * System.out.println("STD_code    : " + STD_code);
	 * System.out.println("Telephone_No    : " + telephone_no);
	 * System.out.println("Mobile    : " + mobile); System.out.println("Email    : "
	 * + email); System.out.println("Category    : " + category);
	 * System.out.println("EWS    : " + ews);
	 * System.out.println("Obc_Sub_Category    : " + obc_sub_category);
	 * System.out.println("CGE_Quota    : " + cge_quota);
	 * System.out.println("Specialization_Pref1    : " + specialization_pref1);
	 * System.out.println("Specialization_Pref2    : " + specialization_pref2);
	 * System.out.println("Specialization_Pref3    : " + specialization_pref3);
	 * System.out.println("Specialization_Pref4    : " + specialization_pref4);
	 * System.out.println("Specialization_Pref5    : " + specialization_pref5);
	 * System.out.println("Diploma_Holder_SCTE    : " + diploma_holder_scte);
	 * System.out.println("Degree    : " + degree); System.out.println("AHSEC    : "
	 * + ahsec); System.out.println("Hslc_Institute    : " + hslc_institute);
	 * System.out.println("Hslc_Board    : " + hslc_board);
	 * System.out.println("Hslc_Subject    : " + hslc_subject);
	 * System.out.println("Hslc_Passing_Year    : " + hslc_passing_year);
	 * System.out.println("Hslc_Marks_Obtained    : " + hslc_marks_obtained);
	 * System.out.println("Hslc_Max_Marks    : " + hslc_max_marks);
	 * System.out.println("Hslc_Percentage    : " + hslc_percentage);
	 * System.out.println("Hs_Institute    : " + hs_institute);
	 * System.out.println("Hs_Board    : " + hs_board);
	 * System.out.println("Hs_Subjects    : " + hs_subjects);
	 * System.out.println("Hs_Passing_Year    : " + hs_passing_year);
	 * System.out.println("Hs_Marks_Obtained    : " + hs_marks_obtained);
	 * System.out.println("Hs_Max_Marks    : " + hs_max_marks);
	 * System.out.println("Hs_Percentage    : " + hs_percentage);
	 * System.out.println("Hs_Subject    : " + hs_subject);
	 * System.out.println("JEE Holder    : " + jeeHolder);
	 * System.out.println("JEE Rank    : " + jeeRank);
	 * System.out.println("JEE Score    : " + jeeScore);
	 * System.out.println("JEE AppNo    : " + jeeAppNo);
	 * System.out.println("CEE Holder    : " + ceeHolder);
	 * System.out.println("CEE Rank    : " + ceeRank);
	 * System.out.println("CEE Score    : " + ceeScore);
	 * System.out.println("CEE AppNo    : " + ceeAppNo);
	 * System.out.println("Photo    : " + photo);
	 * System.out.println("Signature    : " + signature);
	 * System.out.println("Declaration    : " + declaration);
	 * 
	 * // 🔹 CREATE TEMP ENTITY (DTO style) webMaster.setStdRegister(user);
	 * webMaster.setApplicationNo(applicationNo); webMaster.setCname(cname);
	 * webMaster.setFathername(fathername); webMaster.setMothername(mothername);
	 * webMaster.setDob(dob); webMaster.setAge(age); webMaster.setGender(gender);
	 * webMaster.setPer_resident(per_resident);
	 * webMaster.setAddressLine1(addressLine1);
	 * webMaster.setAddressLine2(addressLine2);
	 * webMaster.setAddressLine3(addressLine3); webMaster.setPincode(pincode);
	 * webMaster.setCity(city); webMaster.setDistrict(district);
	 * webMaster.setState(state); webMaster.setNationality(nationality);
	 * webMaster.setSTD_code(STD_code); webMaster.setTelephone_no(telephone_no);
	 * webMaster.setMobile(mobile); webMaster.setEmail(email);
	 * webMaster.setCategory(category); if (obc_sub_category != null) {
	 * webMaster.setObc_sub_category(String.join(",", obc_sub_category)); } if
	 * (cge_quota != null) { webMaster.setCge_quota(String.join(",", cge_quota)); }
	 * webMaster.setEws(ews);
	 * webMaster.setSpecialization_pref1(specialization_pref1);
	 * webMaster.setSpecialization_pref2(specialization_pref2);
	 * webMaster.setSpecialization_pref3(specialization_pref3);
	 * webMaster.setSpecialization_pref4(specialization_pref4);
	 * webMaster.setSpecialization_pref5(specialization_pref5);
	 * webMaster.setDiploma_holder_scte(diploma_holder_scte);
	 * webMaster.setDegree(degree); webMaster.setAhsec(ahsec);
	 * webMaster.setHslc_institute(hslc_institute);
	 * webMaster.setHslc_board(hslc_board); webMaster.setHslc_subject(hslc_subject);
	 * webMaster.setHslc_passing_year(hslc_passing_year);
	 * webMaster.setHslc_marks_obtained(hslc_marks_obtained);
	 * webMaster.setHslc_max_marks(hslc_max_marks);
	 * webMaster.setHslc_percentage(hslc_percentage);
	 * webMaster.setHs_institute(hs_institute); webMaster.setHs_board(hs_board);
	 * webMaster.setHs_subjects(hs_subjects);
	 * webMaster.setHs_passing_year(hs_passing_year);
	 * webMaster.setHs_marks_obtained(hs_marks_obtained);
	 * webMaster.setHs_max_marks(hs_max_marks);
	 * webMaster.setHs_percentage(hs_percentage);
	 * webMaster.setHs_subject(hs_subject); webMaster.setJeeHolder(jeeHolder);
	 * webMaster.setJeeRank(jeeRank); webMaster.setJeeScore(jeeScore);
	 * webMaster.setJeeAppNo(jeeAppNo); webMaster.setCeeHolder(ceeHolder);
	 * webMaster.setCeeRank(ceeRank); webMaster.setCeeScore(ceeScore);
	 * webMaster.setCeeAppNo(ceeAppNo); webMaster.setDeclaration(declaration);
	 * 
	 * 
	 * webMasterService.updateApplication( applicationNo, webMaster, photo,
	 * signature, user );
	 * 
	 * return "redirect:/payment"; }
	 */

	@PostMapping("/update")
	public String updateApplication(

			@RequestParam Long applicationNo, @RequestParam String cname, @RequestParam String fathername,
			@RequestParam String mothername, @RequestParam String dob, @RequestParam String age,
			@RequestParam String gender, @RequestParam String per_resident, @RequestParam String addressLine1,
			@RequestParam String addressLine2, @RequestParam String addressLine3, @RequestParam String pincode,
			@RequestParam String city, @RequestParam String district, @RequestParam String state,
			@RequestParam String nationality, @RequestParam String STD_code, @RequestParam String telephone_no,
			@RequestParam String mobile, @RequestParam String email, @RequestParam String category,
			@RequestParam(required = false) String ews, @RequestParam(required = false) String[] obc_sub_category,
			@RequestParam(required = false) String[] cge_quota, @RequestParam String specialization_pref1,
			@RequestParam String specialization_pref2, @RequestParam String specialization_pref3,
			@RequestParam String specialization_pref4, @RequestParam String specialization_pref5,
			@RequestParam(required = false) String diploma_holder_scte, @RequestParam(required = false) String degree, @RequestParam(required = false) String ahsec,
			@RequestParam String hslc_institute, @RequestParam String hslc_board, @RequestParam String hslc_subject,
			@RequestParam String hslc_passing_year, @RequestParam String hslc_marks_obtained,
			@RequestParam String hslc_max_marks, @RequestParam String hslc_percentage,
			@RequestParam String hs_institute, @RequestParam String hs_board, @RequestParam(required = false) String hs_subjects,
			@RequestParam String hs_passing_year, @RequestParam String hs_marks_obtained,
			@RequestParam String hs_max_marks, @RequestParam String hs_percentage, @RequestParam(required = false) String hs_subject,
			@RequestParam(required = false) String jeeHolder, @RequestParam String jeeRank, @RequestParam String jeeScore,
			@RequestParam String jeeAppNo, @RequestParam(required = false) String ceeHolder, @RequestParam String ceeRank,
			@RequestParam String ceeScore, @RequestParam String ceeAppNo,
			@RequestParam(required = false) MultipartFile photo,
			@RequestParam(required = false) MultipartFile signature, @RequestParam String declaration,
			HttpSession session) throws IOException {

		StdRegisterEntity user = (StdRegisterEntity) session.getAttribute("loggedUser");

		if (user == null) {
			return "redirect:/login";
		}

		// 🔹 1. FETCH EXISTING DATA
		WebMasterEntity webMaster = webMasterRepository.findByApplicationNo(applicationNo)
				.orElseThrow(() -> new RuntimeException("Application not found"));

		System.out.println("===== APPLICATION DATA =====");
		System.out.println("Application No   : " + applicationNo);
		System.out.println("Candidate Name   : " + cname);
		System.out.println("Father Name : " + fathername);
		System.out.println("Mother Name    : " + mothername);
		System.out.println("DOB    : " + dob);
		System.out.println("Age    : " + age);
		System.out.println("Gender    : " + gender);
		System.out.println("Permanent Resident    : " + per_resident);
		System.out.println("AddressLine1    : " + addressLine1);
		System.out.println("AddressLine2    : " + addressLine2);
		System.out.println("AddressLine3    : " + addressLine3);
		System.out.println("Pin Code    : " + pincode);
		System.out.println("City    : " + city);
		System.out.println("District    : " + district);
		System.out.println("State    : " + state);
		System.out.println("Nationality    : " + nationality);
		System.out.println("STD_code    : " + STD_code);
		System.out.println("Telephone_No    : " + telephone_no);
		System.out.println("Mobile    : " + mobile);
		System.out.println("Email    : " + email);
		System.out.println("Category    : " + category);
		System.out.println("EWS    : " + ews);
		System.out.println("Obc_Sub_Category    : " + obc_sub_category);
		System.out.println("CGE_Quota    : " + cge_quota);
		System.out.println("Specialization_Pref1    : " + specialization_pref1);
		System.out.println("Specialization_Pref2    : " + specialization_pref2);
		System.out.println("Specialization_Pref3    : " + specialization_pref3);
		System.out.println("Specialization_Pref4    : " + specialization_pref4);
		System.out.println("Specialization_Pref5    : " + specialization_pref5);
		System.out.println("Diploma_Holder_SCTE    : " + diploma_holder_scte);
		System.out.println("Degree    : " + degree);
		System.out.println("AHSEC    : " + ahsec);
		System.out.println("Hslc_Institute    : " + hslc_institute);
		System.out.println("Hslc_Board    : " + hslc_board);
		System.out.println("Hslc_Subject    : " + hslc_subject);
		System.out.println("Hslc_Passing_Year    : " + hslc_passing_year);
		System.out.println("Hslc_Marks_Obtained    : " + hslc_marks_obtained);
		System.out.println("Hslc_Max_Marks    : " + hslc_max_marks);
		System.out.println("Hslc_Percentage    : " + hslc_percentage);
		System.out.println("Hs_Institute    : " + hs_institute);
		System.out.println("Hs_Board    : " + hs_board);
		System.out.println("Hs_Subjects    : " + hs_subjects);
		System.out.println("Hs_Passing_Year    : " + hs_passing_year);
		System.out.println("Hs_Marks_Obtained    : " + hs_marks_obtained);
		System.out.println("Hs_Max_Marks    : " + hs_max_marks);
		System.out.println("Hs_Percentage    : " + hs_percentage);
		System.out.println("Hs_Subject    : " + hs_subject);
		System.out.println("JEE Holder    : " + jeeHolder);
		System.out.println("JEE Rank    : " + jeeRank);
		System.out.println("JEE Score    : " + jeeScore);
		System.out.println("JEE AppNo    : " + jeeAppNo);
		System.out.println("CEE Holder    : " + ceeHolder);
		System.out.println("CEE Rank    : " + ceeRank);
		System.out.println("CEE Score    : " + ceeScore);
		System.out.println("CEE AppNo    : " + ceeAppNo);
		System.out.println("Photo    : " + photo);
		System.out.println("Signature    : " + signature);
		System.out.println("Declaration    : " + declaration);

		WebMasterEntity newData = new WebMasterEntity();

		newData.setApplicationNo(applicationNo);
		newData.setCname(cname);
		newData.setFathername(fathername);
		newData.setMothername(mothername);
		newData.setDob(dob);
		newData.setAge(age);
		newData.setGender(gender);
		newData.setPer_resident(per_resident);
		newData.setAddressLine1(addressLine1);
		newData.setAddressLine2(addressLine2);
		newData.setAddressLine3(addressLine3);
		newData.setPincode(pincode);
		newData.setCity(city);
		newData.setDistrict(district);
		newData.setState(state);
		newData.setNationality(nationality);
		newData.setSTD_code(STD_code);
		newData.setTelephone_no(telephone_no);
		newData.setMobile(mobile);
		newData.setEmail(email);
		newData.setCategory(category);
		newData.setEws(ews);
		newData.setCategory(category);
		if (obc_sub_category != null) {
			newData.setObc_sub_category(String.join(",", obc_sub_category));
		}
		if (cge_quota != null) {
			newData.setCge_quota(String.join(",", cge_quota));
		}
		newData.setSpecialization_pref1(specialization_pref1);
		newData.setSpecialization_pref2(specialization_pref2);
		newData.setSpecialization_pref3(specialization_pref3);
		newData.setSpecialization_pref4(specialization_pref4);
		newData.setSpecialization_pref5(specialization_pref5);
		newData.setDiploma_holder_scte(diploma_holder_scte);
		newData.setDegree(degree);
		newData.setAhsec(ahsec);
		newData.setHslc_institute(hslc_institute);
		newData.setHslc_board(hslc_board);
		newData.setHslc_subject(hslc_subject);
		newData.setHslc_passing_year(hslc_passing_year);
		newData.setHslc_marks_obtained(hslc_marks_obtained);
		newData.setHslc_max_marks(hslc_max_marks);
		newData.setHslc_percentage(hslc_percentage);
		newData.setHs_institute(hs_institute);
		newData.setHs_board(hs_board);
		newData.setHs_subjects(hs_subjects);
		newData.setHs_passing_year(hs_passing_year);
		newData.setHs_marks_obtained(hs_marks_obtained);
		newData.setHs_max_marks(hs_max_marks);
		newData.setHs_percentage(hs_percentage);
		newData.setHs_subject(hs_subject);
		newData.setJeeHolder(jeeHolder);
		newData.setJeeRank(jeeRank);
		newData.setJeeScore(jeeScore);
		newData.setJeeAppNo(jeeAppNo);
		newData.setCeeHolder(ceeHolder);
		newData.setCeeRank(ceeRank);
		newData.setCeeScore(ceeScore);
		newData.setCeeAppNo(ceeAppNo);
		newData.setDeclaration(declaration);
		

		webMasterService.updateApplication(applicationNo, newData, photo, signature, user);

		return "redirect:/welcome";
	}

}