public class Member extends Pelanggan {
    private int poinMember;

    public Member(String nama, String no) {
        super(nama, no);
        this.tipeMember = "Member"; 
        this.poinMember = 100;      
    }

    public int getPoinMember() {
        return poinMember;
    }

    public void tambahPoin(int tambahan) {
        this.poinMember += tambahan;
    }
}