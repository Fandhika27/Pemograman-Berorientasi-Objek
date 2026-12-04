public class vipMember extends Pelanggan {
    private int diskonVip;

    public vipMember(String nama, String no) {
        super(nama, no);
        this.tipeMember = "VIP Member";
        this.diskonVip = 1000000;
    }

    public int getDiskonVip() {
        return diskonVip;
    }
}