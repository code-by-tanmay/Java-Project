package com.example.guardianshield;

public class Leave {
    private String dateFrom;
    private String dateTo;
    private String typeOfLeave;

    public String getSubtypeOfLeave() {
        return subtypeOfLeave;
    }

    public void setSubtypeOfLeave(String subtypeOfLeave) {
        this.subtypeOfLeave = subtypeOfLeave;
    }

    private String subtypeOfLeave;
    private String reason;
    private String status;

    // Constructor
    public Leave(String dateFrom, String dateTo, String typeOfLeave,String subtypeOfLeave, String reason, String status) {
        this.dateFrom = dateFrom;
        this.dateTo = dateTo;
        this.typeOfLeave = typeOfLeave;
        this.subtypeOfLeave = subtypeOfLeave;
        this.reason = reason;
        this.status = status;
    }

    // Getters
    public String getDateFrom() {
        return dateFrom;
    }

    public String getDateTo() {
        return dateTo;
    }

    public String getTypeOfLeave() {
        return typeOfLeave;
    }

    public String getReason() {
        return reason;
    }

    public String getStatus() {
        return status;
    }
}
