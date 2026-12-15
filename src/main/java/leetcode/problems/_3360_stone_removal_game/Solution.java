package leetcode.problems._3360_stone_removal_game;

class Solution {

    public boolean canAliceWin(int n) {

        int remove = 10;
        boolean aliceWin = true;
        while (n >= 0) {
            n -= remove;
            aliceWin = !aliceWin;
            remove--;
        }

        return aliceWin;
    }
}
