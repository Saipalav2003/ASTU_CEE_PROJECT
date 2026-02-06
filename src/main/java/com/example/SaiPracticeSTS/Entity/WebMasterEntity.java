package com.example.SaiPracticeSTS.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "webmaster")
public class WebMasterEntity {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
    @ManyToOne
    @JoinColumn(name = "student")
    private StdRegisterEntity stdRegister;

    @Column(name = "applicationNo")
    private Long applicationNo;

    @Column(name = "cname")
    private String cname;
    
    @Column(name = "fathername")
    private String fathername;

    @Column(name = "mothername")
    private String mothername;

    @Column(name = "dob")
    private String dob;

    @Column(name = "age")
    private String age;

    @Column(name = "gender")
    private String gender;

    @Column(name = "per_resident")
    private String per_resident;

    @Column(name = "addressLine1")
    private String addressLine1;

    @Column(name = "addressLine2")
    private String addressLine2;
    
    @Column(name = "addressLine3")
    private String addressLine3;
    
    @Column(name = "pincode")
    private String pincode;
    
    @Column(name = "city")
    private String city;
    
    @Column(name = "district")
    private String district;
    
    @Column(name = "state")
    private String state;
    
    @Column(name = "nationality")
    private String nationality;
    
    @Column(name = "STD_code")
    private String STD_code;
    
    @Column(name = "telephone_no")
    private String telephone_no;
    
    @Column(name = "mobile")
    private String mobile;
    
    @Column(name = "email")
    private String email;
    
    @Column(name = "category")
    private String category;
    
    @Column(name = "ews")
    private String ews;
    
    @Column(name = "obc_sub_category")
    private String obc_sub_category;
    
    @Column(length = 500)
    private String cge_quota;
    
    @Column(name = "specialization_pref1")
    private String specialization_pref1;
    
    @Column(name = "specialization_pref2")
    private String specialization_pref2;
    
    @Column(name = "specialization_pref3")
    private String specialization_pref3;
    
    @Column(name = "specialization_pref4")
    private String specialization_pref4;
    
    @Column(name = "specialization_pref5")
    private String specialization_pref5;
    
    @Column(name = "diploma_holder_scte")
    private String diploma_holder_scte;
    
    @Column(name = "degree")
    private String degree;
    
    @Column(name = "ahsec")
    private String ahsec;
    
    @Column(name = "hslc_institute")
    private String hslc_institute;
    
    @Column(name = "hslc_board")
    private String hslc_board;
    
    @Column(name = "hslc_subject")
    private String hslc_subject;
    
    @Column(name = "hslc_passing_year")
    private String hslc_passing_year;
    
    @Column(name = "hslc_marks_obtained")
    private String hslc_marks_obtained;
    
    @Column(name = "hslc_max_marks")
    private String hslc_max_marks;
    
    @Column(name = "hslc_percentage")
    private String hslc_percentage;
    
    @Column(name = "hs_institute")
    private String hs_institute;
    
    @Column(name = "hs_board")
    private String hs_board;
    
    @Column(name = "hs_subjects")
    private String hs_subjects;
    
    @Column(name = "hs_passing_year")
    private String hs_passing_year;
    
    @Column(name = "hs_marks_obtained")
    private String hs_marks_obtained;
    
    @Column(name = "hs_max_marks")
    private String hs_max_marks;
    
    @Column(name = "hs_percentage")
    private String hs_percentage;
    
    @Column(name = "hs_subject")
    private String hs_subject;
    
    @Column(name = "jeeHolder")
    private String jeeHolder;
    
    @Column(name = "jeeRank")
    private String jeeRank;
    
    @Column(name = "jeeScore")
    private String jeeScore;
    
    @Column(name = "jeeAppNo")
    private String jeeAppNo;
    
    @Column(name = "ceeHolder")
    private String ceeHolder;
    
    @Column(name = "ceeRank")
    private String ceeRank;
    
    @Column(name = "ceeScore")
    private String ceeScore;
    
    @Column(name = "ceeAppNo")
    private String ceeAppNo;
    
    @Column(name = "photo")
    private String photo;
    
    @Column(name = "signature")
    private String signature;
    
    @Column(name = "declaration")
    private String declaration;
    
    @Column(name = "application_date")
    private LocalDateTime application_date;
    
    @Column(name = "status")
    private Integer status;
    
    @Column(name = "update_date")
    private LocalDateTime update_date;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public StdRegisterEntity getStdRegister() {
		return stdRegister;
	}

	public void setStdRegister(StdRegisterEntity stdRegister) {
		this.stdRegister = stdRegister;
	}

	public Long getApplicationNo() {
		return applicationNo;
	}

	public void setApplicationNo(Long applicationNo) {
		this.applicationNo = applicationNo;
	}

	public String getCname() {
		return cname;
	}

	public void setCname(String cname) {
		this.cname = cname;
	}

	public String getFathername() {
		return fathername;
	}

	public void setFathername(String fathername) {
		this.fathername = fathername;
	}

	public String getMothername() {
		return mothername;
	}

	public void setMothername(String mothername) {
		this.mothername = mothername;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getPer_resident() {
		return per_resident;
	}

	public void setPer_resident(String per_resident) {
		this.per_resident = per_resident;
	}

	public String getAddressLine1() {
		return addressLine1;
	}

	public void setAddressLine1(String addressLine1) {
		this.addressLine1 = addressLine1;
	}

	public String getAddressLine2() {
		return addressLine2;
	}

	public void setAddressLine2(String addressLine2) {
		this.addressLine2 = addressLine2;
	}

	public String getAddressLine3() {
		return addressLine3;
	}

	public void setAddressLine3(String addressLine3) {
		this.addressLine3 = addressLine3;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public String getSTD_code() {
		return STD_code;
	}

	public void setSTD_code(String STD_code) {
		this.STD_code = STD_code;
	}

	public String getTelephone_no() {
		return telephone_no;
	}

	public void setTelephone_no(String telephone_no) {
		this.telephone_no = telephone_no;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getEws() {
		return ews;
	}

	public void setEws(String ews) {
		this.ews = ews;
	}

	public String getObc_sub_category() {
		return obc_sub_category;
	}

	public void setObc_sub_category(String obc_sub_category) {
		this.obc_sub_category = obc_sub_category;
	}

	public String getCge_quota() {
		return cge_quota;
	}

	public void setCge_quota(String cge_quota) {
		this.cge_quota = cge_quota;
	}

	public String getSpecialization_pref1() {
		return specialization_pref1;
	}

	public void setSpecialization_pref1(String specialization_pref1) {
		this.specialization_pref1 = specialization_pref1;
	}

	public String getSpecialization_pref2() {
		return specialization_pref2;
	}

	public void setSpecialization_pref2(String specialization_pref2) {
		this.specialization_pref2 = specialization_pref2;
	}

	public String getSpecialization_pref3() {
		return specialization_pref3;
	}

	public void setSpecialization_pref3(String specialization_pref3) {
		this.specialization_pref3 = specialization_pref3;
	}

	public String getSpecialization_pref4() {
		return specialization_pref4;
	}

	public void setSpecialization_pref4(String specialization_pref4) {
		this.specialization_pref4 = specialization_pref4;
	}

	public String getSpecialization_pref5() {
		return specialization_pref5;
	}

	public void setSpecialization_pref5(String specialization_pref5) {
		this.specialization_pref5 = specialization_pref5;
	}

	public String getDiploma_holder_scte() {
		return diploma_holder_scte;
	}

	public void setDiploma_holder_scte(String diploma_holder_scte) {
		this.diploma_holder_scte = diploma_holder_scte;
	}

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

	public String getAhsec() {
		return ahsec;
	}

	public void setAhsec(String ahsec) {
		this.ahsec = ahsec;
	}

	public String getHslc_institute() {
		return hslc_institute;
	}

	public void setHslc_institute(String hslc_institute) {
		this.hslc_institute = hslc_institute;
	}

	public String getHslc_board() {
		return hslc_board;
	}

	public void setHslc_board(String hslc_board) {
		this.hslc_board = hslc_board;
	}

	public String getHslc_subject() {
		return hslc_subject;
	}

	public void setHslc_subject(String hslc_subject) {
		this.hslc_subject = hslc_subject;
	}

	public String getHslc_passing_year() {
		return hslc_passing_year;
	}

	public void setHslc_passing_year(String hslc_passing_year) {
		this.hslc_passing_year = hslc_passing_year;
	}

	public String getHslc_marks_obtained() {
		return hslc_marks_obtained;
	}

	public void setHslc_marks_obtained(String hslc_marks_obtained) {
		this.hslc_marks_obtained = hslc_marks_obtained;
	}

	public String getHslc_max_marks() {
		return hslc_max_marks;
	}

	public void setHslc_max_marks(String hslc_max_marks) {
		this.hslc_max_marks = hslc_max_marks;
	}

	public String getHslc_percentage() {
		return hslc_percentage;
	}

	public void setHslc_percentage(String hslc_percentage) {
		this.hslc_percentage = hslc_percentage;
	}

	public String getHs_institute() {
		return hs_institute;
	}

	public void setHs_institute(String hs_institute) {
		this.hs_institute = hs_institute;
	}

	public String getHs_board() {
		return hs_board;
	}

	public void setHs_board(String hs_board) {
		this.hs_board = hs_board;
	}

	public String getHs_subjects() {
		return hs_subjects;
	}

	public void setHs_subjects(String hs_subjects) {
		this.hs_subjects = hs_subjects;
	}

	public String getHs_passing_year() {
		return hs_passing_year;
	}

	public void setHs_passing_year(String hs_passing_year) {
		this.hs_passing_year = hs_passing_year;
	}

	public String getHs_marks_obtained() {
		return hs_marks_obtained;
	}

	public void setHs_marks_obtained(String hs_marks_obtained) {
		this.hs_marks_obtained = hs_marks_obtained;
	}

	public String getHs_max_marks() {
		return hs_max_marks;
	}

	public void setHs_max_marks(String hs_max_marks) {
		this.hs_max_marks = hs_max_marks;
	}

	public String getHs_percentage() {
		return hs_percentage;
	}

	public void setHs_percentage(String hs_percentage) {
		this.hs_percentage = hs_percentage;
	}

	public String getHs_subject() {
		return hs_subject;
	}

	public void setHs_subject(String hs_subject) {
		this.hs_subject = hs_subject;
	}

	public String getJeeHolder() {
		return jeeHolder;
	}

	public void setJeeHolder(String jeeHolder) {
		this.jeeHolder = jeeHolder;
	}

	public String getJeeRank() {
		return jeeRank;
	}

	public void setJeeRank(String jeeRank) {
		this.jeeRank = jeeRank;
	}

	public String getJeeScore() {
		return jeeScore;
	}

	public void setJeeScore(String jeeScore) {
		this.jeeScore = jeeScore;
	}

	public String getJeeAppNo() {
		return jeeAppNo;
	}

	public void setJeeAppNo(String jeeAppNo) {
		this.jeeAppNo = jeeAppNo;
	}

	public String getCeeHolder() {
		return ceeHolder;
	}

	public void setCeeHolder(String ceeHolder) {
		this.ceeHolder = ceeHolder;
	}

	public String getCeeRank() {
		return ceeRank;
	}

	public void setCeeRank(String ceeRank) {
		this.ceeRank = ceeRank;
	}

	public String getCeeScore() {
		return ceeScore;
	}

	public void setCeeScore(String ceeScore) {
		this.ceeScore = ceeScore;
	}

	public String getCeeAppNo() {
		return ceeAppNo;
	}

	public void setCeeAppNo(String ceeAppNo) {
		this.ceeAppNo = ceeAppNo;
	}

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	public String getSignature() {
		return signature;
	}

	public void setSignature(String signature) {
		this.signature = signature;
	}

	public String getDeclaration() {
		return declaration;
	}

	public void setDeclaration(String declaration) {
		this.declaration = declaration;
	}

	public LocalDateTime getApplication_date() {
		return application_date;
	}

	public void setApplication_date(LocalDateTime application_date) {
		this.application_date = application_date;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public LocalDateTime getUpdate_date() {
		return update_date;
	}

	public void setUpdate_date(LocalDateTime update_date) {
		this.update_date = update_date;
	}

	
}