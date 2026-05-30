package ticketbooking.entities;

import java.util.Date;

public class Ticket {
    private String ticketId;
    private String userId;
    private Date dateOfTravel;
    private String source;
    private String destination;
    private Train train;
    public Ticket (){}
    public Ticket(String ticketId, String userId, Date dateOfTravel, String source, String destination, Train train) {
        this.ticketId = ticketId;
        this.userId = userId;
        this.dateOfTravel = dateOfTravel;
        this.source = source;
        this.destination = destination;
        this.train = train;
    }
    public String getTicketInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("Ticket Id: ").append(ticketId).append("\n");
        sb.append("User Id: ").append(userId).append("\n");
        sb.append("Date of Travel: ").append(dateOfTravel.toString()).append("\n");
        sb.append("Source: ").append(source).append("\n");
        sb.append("Destination: ").append(destination).append("\n");
        sb.append("Train Info: ").append(train.getTrainInfo()).append("\n");
        return sb.toString();
    }
    //getters and setters
    public String getTicketId() {
        return ticketId;
    }   
    public String getUserId() {
        return userId;
    }
    public Date getDateOfTravel() {
        return dateOfTravel;
    }
    public String getSource() {
        return source;
    }
    public String getDestination() {
        return destination;
    }
    public Train getTrain() {
        return train;
    }
    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }
    public void setUserId(String userId) {
        this.userId = userId;
    }
    public void setDateOfTravel(Date dateOfTravel) {
        this.dateOfTravel = dateOfTravel;
    }
    public void setSource(String source) {
        this.source = source;
    }
    public void setDestination(String destination) {
        this.destination = destination;
    }
    public void setTrain(Train train) {
        this.train = train;
    }

}