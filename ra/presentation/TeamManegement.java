package ra.presentation;
import ra.business.TeamBusiness;
import ra.entity.Team;
import java.util.Scanner;
public class TeamManegement {
    public static void main(String[] args) {
        TeamBusiness teamBusiness=TeamBusiness.getInstance();
        Scanner sc=new Scanner(System.in);
        while (true){
            System.out.println("""
            ********** QUẢN LÝ ĐỘI THI KÉO CO **********
            1. Hiển thị danh sách toàn bộ đội thi
            2. Thêm mới đội thi
            3. Xóa sinh viên theo mã mã đội
            4. Xóa sinh viên theo mã sinh viên
            5. Tìm kiếm sinh viên theo mã đội
            6. Tìm ứng cử viên vô địch dựa trên cân ặng trung bình 
            7. Sắp xếp danh sách theo đội thi giảm dần theo cân nặng trung bình
            8. Thoát Lựa chọn của bạn: """);
            int choice =  sc.nextInt();
            while(true){
                try{
                    choice = Integer.parseInt(sc.nextLine());
                    break;
                }catch (NumberFormatException e){
                    System.out.println("Vui lòng điền lại");
                }
            }
            switch (choice){
                case 1:
                    TeamBusiness.showList();
                    break;
                case 2:
                    while (true){
                       System.out.println("Nhap Ma Doi Thi: ");
                      String id=sc.nextLine();
                       Team newTeam= new Team();
                      newTeam.setTeamId(id);
                      newTeam.inputData(sc);
                      teamBusiness.addTeam(newTeam);
                      System.out.println("Ban muon tiep tuc them (y)?");
                       if (!sc.nextLine().equalsIgnoreCase("y")){
                           break;
                       }
                   }
                   break;
                case 3:
                {System.out.println("Nhap ma doi: ");
                   String id=sc.nextLine();
                   teamBusiness.updateInfo(id,sc);
                 break;}
                case 4:{
                    System.out.println("Nhap ma doi: ");
                    String id=sc.nextLine();
                    teamBusiness.deleteTeam(id);
                    break;
                }
                case 5:{
                    {
                   System.out.println("Nhap sinh vien theo ma doi muon tim: ");
                   String id= sc.nextLine();
                   teamBusiness.searchById(id);
                  break;}
                }
                case 6:{
                 teamBusiness.filterByAverageWeight();
                  break;}
                case 7:{
                  teamBusiness.sortAverageWeight();
                   break;}
                case 8:{
                    System.out.println("Thoat");
                    System.exit(0);
                    break;}
                    default:
                        System.out.println("Lua chon lai trong menu");
                }
            }
            }
            }
































