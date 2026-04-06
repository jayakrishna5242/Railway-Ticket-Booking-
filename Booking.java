package model;

public class Booking {
    private int id;
    private int trainId;
    private String passengerName;
    private String pnr;

    public Booking(int id, int trainId, String passengerName, String pnr) {
        this.id = id;
        this.trainId = trainId;
        this.passengerName = passengerName;
        this.pnr = pnr;
    }

    public int getId() { return id; }
    public int getTrainId() { return trainId; }
    public String getPassengerName() { return passengerName; }
    public String getPnr() { return pnr; }
}
