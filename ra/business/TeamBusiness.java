package ra.business;
import ra.entity.Team;
import java.util.*;
public class TeamBusiness {
    static List<Team> teamList;
    // Design Pattern
    private static TeamBusiness instance;
    private TeamBusiness(){
        teamList=new ArrayList<>();
    }
    public static TeamBusiness getInstance(){
        if(instance==null){
            instance=new TeamBusiness();
        }
        return instance;
    }
    // hien thi danh sach
    public static void showList(){
        if(teamList.isEmpty()){
            System.out.println("Danh sach rong !!!");
            return;
        }
        System.out.println("===SHOW LIST===");
        teamList.forEach(Team::displayData);

        System.out.println("===============");
    }

    // them tai lieu
    public void addTeam(Team newTeam){
        // check trung id
        if(findID(newTeam.getTeamId())){
            System.out.println("Id da ton tai !!!");
            return;
        }
        teamList.add(newTeam);
    }

    // cap nhat thong tin
    public void updateInfo(String id, Scanner sc){
        // tim id de sua
        if(!findID(id)){
            System.out.println("Khong tim thay id "+id);
            return;
        }
        Optional<Team> optionalTeam= teamList.stream()
                .filter(d-> d.getTeamId().equals(id))
                .findFirst();
        Team team =optionalTeam.get();

        // menu lua chon thong tin muon cap nhat
        System.out.println("""
        ===== CHON THONG TIN MUON CHINH SUA =====
        1. teamName
        2. memberCount
        3. averageWeight       """);
        System.out.print("Lua chon cua ban: ");
        // validate du lieu chon
        int choice;
        while (true){
            try{
                choice=Integer.parseInt(sc.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so hop le !!!");
            }
        }
        // switch-case
        // dung vong lap de nhap den khi nao thoa man
        switch (choice){
            case 1:
                while (true){
                    System.out.println("Nhap ten: ");
                    String newName=sc.nextLine();
                    if(newName.trim().isEmpty()){
                        System.out.println("Ten khong duoc de trong !!!");
                    }else{
                        team.setTeamName(newName);
                        break;
                    }
                }
                break;
            case 2:
                while (true){
                    System.out.println("Nhap memberCount: ");
                    try{
                        int newSize=Integer.parseInt(sc.nextLine());
                        if(newSize>9){
                            team.setMemberCount(newSize);
                            break;
                        }else{
                            System.out.println("So luong thanh vien - Phai tu 10 tro len !!");
                        }
                    }catch (NumberFormatException e){
                        System.out.println("So thanh vien trong doi phai la so nguyen!!!!");
                    }
                }
                break;
            case 3:
                while (true){
                    System.out.println("Nhap so can nang: ");
                    try{
                        double newWeight=Double.parseDouble(sc.nextLine());
                        if(newWeight>=60){
                            team.setAverageWeight(newWeight);
                            break;
                        }else{
                            System.out.println("Can nang phai lon hon 0");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Can nang phai la so nguyen ");
                    }
                }
                break;
            default:
                System.out.println("Lua chon cua ban khong co trong menu");
        };
    }

    // tim kiem theo id
    public void searchById(String id){

        List<Team> listSearch= teamList.stream()
                .filter(d->d.getTeamId().contains(id))
                .toList();
        if(listSearch.isEmpty()){
            System.out.println("Khong tim thay du lieu nao");
            return;
        }
        // hien thi thong tin chi tiet
        System.out.printf("|%5s|%20s|%10s|%10s|\n",
                "ID","NAME","memberCount","averageWeight");
        listSearch.forEach(Team::displayData);
        System.out.println("==================================");
    }

    // Xoa
    public void deleteTeam(String id){
        int sizeBefore=teamList.size();// so phan tu truoc khi xoa
        teamList.removeIf(d-> d.getTeamId().equals(id));
        int sizeAfter= teamList.size();
        if(sizeBefore==sizeAfter){// so luong truoc va sau khi xoa bang nhau -> ko ton tai id
            System.out.println("Ma khong ton tai ");
        }else{
            System.out.println("Xoa thanh cong ma "+id);
        }

    }

    // Sap xep Ung cu vien vo dich dua tren can nang tung binh
    public void sortAverageWeight(){
        teamList.sort(Comparator.comparing(Team::getAverageWeight));
        System.out.println("==================================");
        System.out.println("DANH SACH SAU KHI SAP XEP");
        System.out.printf("|%5s|%20s|%10s|%10s|\n",
                "ID","TEAMNAME","MEMBERCOUNT","AVERAGEWEIGHT");
        teamList.forEach(Team::displayData);
        System.out.println("==================================");
    }

    // loc danh sach doi thi giam dan theo can nang trung binh
    public void filterByAverageWeight(){
        List<Team> filterList=
                teamList.stream().filter(d->d.getAverageWeight()>=60).toList().reversed();
        System.out.println("DANH SACH team");
        System.out.printf("|%5s|%20s|%10s|%10s|\n",
                "ID","NAME","MEMBERCOUNT","AVERAGEWEIGHT");
        filterList.forEach(Team::displayData);
        System.out.println("==================================");
    }


    // check tim ID
    public boolean findID(String id){
        List<Team> check= teamList.stream()
                .filter(d->d.getTeamId().equals(id))
                .toList();
        if(check.isEmpty()){
            return false;// neu ko tim thay
        }else{
            return true;// neu tim thay
        }
    }
}
