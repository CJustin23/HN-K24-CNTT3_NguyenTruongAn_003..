package ra.entity;
import java.util.Scanner;
public class Team {
    private String teamId;
    private String teamName;
    private int memberCount ;
    private double averageWeight;
    public Team() {
    }
    public Team(String teamId, String teamName, int memberCount, double averageWeight) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.memberCount = memberCount;
        this.averageWeight = averageWeight;
    }

    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public int getMemberCount() {
        return memberCount;
    }

    public void setMemberCount(int memberCount) {
        this.memberCount = memberCount;
    }

    public double getAverageWeight() {
        return averageWeight;
    }

    public void setAverageWeight(double averageWeight) {
        this.averageWeight = averageWeight;
    }
    // inputData
    public void inputData(Scanner sc){
        // nhap name, validate chuoi rong
        while (true){
            System.out.println("Nhap ten: ");
            this.teamName=sc.nextLine();
            if(this.teamName.trim().isEmpty()){
                System.out.println("Ten  khong duoc de trong !!!");
            }else{
                break;
            }
        }
        // nhap 
        while (true){
            System.out.println("Nhap : ");
            try{
                this.averageWeight=Double.parseDouble(sc.nextLine());
                if(this.averageWeight>=60){
                    break;
                }else{
                    System.out.println("averageWeight phai lon hon 60 !!");
                }
            }catch (NumberFormatException e){
                System.out.println("averageWeight phai la so thuc!!!!");
            }
        }
        // nhap 
        while (true){
            System.out.println("Nhap : ");
            try{
                this.memberCount=Integer.parseInt(sc.nextLine());
                if(this.memberCount>=10){
                    break;
                }else{
                    System.out.println("memberCount phai lon hon = 10");
                }
            } catch (NumberFormatException e) {
                System.out.println("memberCount phai la so nguyen ");
            }
        }
    }

    // displayData
    public void displayData(){
        System.out.printf("|%s|%s|%10d|%10f|\n",
                this.teamId,this.teamName,this.memberCount,this.averageWeight);
    }
}
