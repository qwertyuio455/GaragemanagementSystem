package model;

import java.time.LocalDateTime;

public class Assignment {
    private int id;
    private LocalDateTime dateTime;
    private String note;
    private int technicalStaffId;

    private Staff technicalStaff;

    public Assignment(){}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public LocalDateTime getDateTime() { return dateTime; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public int getTechnicalStaffId() { return technicalStaffId; }
    public void setTechnicalStaffId(int technicalStaffId) { this.technicalStaffId = technicalStaffId; }

    public Staff getTechnicalStaff() { return technicalStaff; }
    public void setTechnicalStaff(Staff technicalStaff) { this.technicalStaff = technicalStaff; }
}
