package plugin.ultraprefix.main.auction;

public class AuctionItemPrefix
{
    private int summa;
    private String ownername;
    private String name;
    private long startTime;
    
    public AuctionItemPrefix(final String name, final String ownername, final int summa, final long startTime) {
        this.summa = summa;
        this.name = name;
        this.ownername = ownername;
        this.startTime = startTime;
    }
    
    public int getSumma() {
        return this.summa;
    }
    
    public void setSumma(final int summa) {
        this.summa = summa;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setStartTime(final long time) {
        this.startTime = time;
    }
    
    public long getStartTime() {
        return this.startTime;
    }
    
    public void setOwnername(final String nameowner) {
        this.ownername = nameowner;
    }
    
    public String getOwnerName() {
        return this.ownername;
    }
}
