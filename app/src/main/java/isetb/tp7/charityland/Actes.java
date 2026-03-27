package isetb.tp7.charityland;

public class Actes {
    private  String reference;
    private  String status;

    public Actes(String reference, String status) {
        this.reference = reference;
        this.status = status;
    }
    public Actes() {

    }
    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
