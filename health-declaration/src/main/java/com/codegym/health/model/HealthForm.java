package com.codegym.health.model;

import java.util.List;

public class HealthForm {
    private String fullName;
    private Integer birthYear;
    private String gender;
    private String nationality;
    private String idNumber;

    private String travelInfo;
    private String vehicleNumber;
    private String seatNumber;

    private String startDate;
    private String endDate;
    private String visitedPlaces;

    private String province;
    private String district;
    private String ward;
    private String address;
    private String phone;
    private String email;

    private List<String> symptoms;
    private List<String> exposureHistory;

    public HealthForm() {
    }

    public HealthForm(String fullName, Integer birthYear, String gender, String nationality, String idNumber,
                      String travelInfo, String vehicleNumber, String seatNumber,
                      String startDate, String endDate, String visitedPlaces,
                      String province, String district, String ward, String address, String phone, String email,
                      List<String> symptoms, List<String> exposureHistory) {
        this.fullName = fullName;
        this.birthYear = birthYear;
        this.gender = gender;
        this.nationality = nationality;
        this.idNumber = idNumber;
        this.travelInfo = travelInfo;
        this.vehicleNumber = vehicleNumber;
        this.seatNumber = seatNumber;
        this.startDate = startDate;
        this.endDate = endDate;
        this.visitedPlaces = visitedPlaces;
        this.province = province;
        this.district = district;
        this.ward = ward;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.symptoms = symptoms;
        this.exposureHistory = exposureHistory;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Integer getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(Integer birthYear) {
        this.birthYear = birthYear;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    public String getTravelInfo() {
        return travelInfo;
    }

    public void setTravelInfo(String travelInfo) {
        this.travelInfo = travelInfo;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getVisitedPlaces() {
        return visitedPlaces;
    }

    public void setVisitedPlaces(String visitedPlaces) {
        this.visitedPlaces = visitedPlaces;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getWard() {
        return ward;
    }

    public void setWard(String ward) {
        this.ward = ward;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<String> getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(List<String> symptoms) {
        this.symptoms = symptoms;
    }

    public List<String> getExposureHistory() {
        return exposureHistory;
    }

    public void setExposureHistory(List<String> exposureHistory) {
        this.exposureHistory = exposureHistory;
    }
}
