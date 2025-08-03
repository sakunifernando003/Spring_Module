package org.example.dto;

public class UserDTO {

    private String uId;
    private String uName;
    private String uAddress;

    public UserDTO() {

    }
    public UserDTO(String uId, String uName, String uAddress) {
        this.uId = uId;
        this.uName = uName;
        this.uAddress = uAddress;

    }
    public String getuId() {
        return uId;
    }
    public void setuId(String uId) {
        this.uId = uId;

    }
    public String getuName(String saku) {
        return uName;
    }
    public void setuName(String uName) {
        this.uName = uName;
    }
    public String getuAddress(String panadura) {
        return uAddress;
    }
    public void setuAddress(String uAddress) {
        this.uAddress = uAddress;

    }

    @Override
    public String toString() {
        return "UserDTO{" +
                "uId='" + uId + '\'' +
                ", uName='" + uName + '\'' +
                ", uAddress='" + uAddress + '\'' +
                '}';
    }
}
