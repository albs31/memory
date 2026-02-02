
public class MemoryGame
{
  public static void main(String[] args) {

    String[] memoryStrings = {"A", "B", "C", "D"};
    MemoryGameGUI game = new MemoryGameGUI();
    game.createBoard(3, true);
 
    boolean KeepPlaying = true;
    int score = 0;
    int rounds = 0;


    while (KeepPlaying)
    {
      String [] randomSeq = RandomPermutation.next(memoryStrings);


      String guess = game.playSequence(randomSeq, 0.5);


      if (guess != null)
      {
        guess = guess.replace (",", "");
        guess = guess.replace (" ", "");


        boolean matched = true;


        for (int i=0; i < randomSeq.length ; i++)
        {
          if (!guess.substring (i, i+1).equals(randomSeq[i]))
          {
            matched = false;
            break;
          }
        }
 
            if (matched)
            {
              game.matched();
              score += 1;
             }
            else
            {
              game.tryAgain();
            }
        rounds ++;
        KeepPlaying = game.playAgain();
      }
      else 
        { 
          KeepPlaying = false;
        }
    }
   
    game.showScore(score, rounds);
    game.quit();
  }
}