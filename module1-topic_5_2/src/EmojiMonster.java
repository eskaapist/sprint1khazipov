import java.util.Random;
import java.util.Scanner;
public class EmojiMonster extends Monster {
    private String image = "\uD83D\uDE21";
    EmojiMonster(int sizeBoard) {
        super(sizeBoard);
    }
    public String getImage() {
        return image;
    }
    public void setImage(String image) {
        this.image = image;
    }
    @Override
    public boolean taskMonster(int difficultGame){
        System.out.println("Найди отличающийся эмодзи и укажите его номер в ответе:");
            int count = 20 * difficultGame;
            int ch = r.nextInt(1,3);
            int x = r.nextInt(1, count);
            for(int i = 1; i <= count; i++)
            {
                if (i == x){
                    if (ch == 1) {
                        System.out.print("\uD83D\uDE31");
                    } else if (ch == 2){
                        System.out.print("\uD83D\uDE11");
                    } else {
                        System.out.print("\uD83D\uDD20");
                    }
                }
                else{
                    if (ch == 1) {
                        System.out.print("\uD83D\uDE28");
                    } else if (ch == 2){
                        System.out.print("\uD83D\uDE10");
                    } else {
                        System.out.print("\uD83D\uDE00");
                    }
                }
                if ( i % 10 == 0)
                {
                    System.out.println();
                }
            }
            Scanner sc = new Scanner(System.in);
            int ans = sc.nextInt();
            if (x == ans) {
                System.out.println("Верно! Ты победил монстра");
                return true;
            }
            System.out.println("Ты проиграл эту битву!");
            return false;


    }
    public boolean taskMonster() {
        return super.taskMonster(0);
    }
}

