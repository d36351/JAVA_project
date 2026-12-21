package game.game_panel;

import java.util.ArrayList;
import java.util.List;

import game.object.EnemyManager;

public class EnemineSpawn  {
    int cliker=0;   
    private List<add> spawnTable = new ArrayList<>();
    final int width =1360;
    final int height=900;
    int[] stage = {0,100,1100,2100,3500,4600,6000,9500,13000,15000,17500,20000};
    
    public  EnemineSpawn(){
        cliker=stage[11];
        for (int i = 0; i < 9; i++) {
            spawnTable.add(new add(stage[1]+i*100,0,50,50," ",1));
            spawnTable.add(new add(stage[1]+i*100,0,width,50," ",-1));
        }
        for (int i = 0; i < 5; i++) {
            spawnTable.add(new add(stage[1]+500+i*100,0,width/2+25,0,"ed ",1));
            spawnTable.add(new add(stage[1]+500+i*100,0,width/2+25,0,"ed ",-1));
        }
        //1.1階怪堆
        
            
        
        //2.2
        for (int i = 0; i < 5; i++) {
            spawnTable.add(new add(stage[2]+i*200,1,50,50," ",1));
            spawnTable.add(new add(stage[2]+i*200,1,width,50," ",-1));
        }

        
        //3.1+2
        for (int i = 0; i < 3; i++) {
            spawnTable.add(new add(stage[3]+150+i*300,1,50,50," ",1));
            spawnTable.add(new add(stage[3]+150+i*300,1,width,50," ",-1));
            spawnTable.add(new add(stage[3]+i*300,1,width/2+25,50," ",1));
            spawnTable.add(new add(stage[3]+i*300,1,width/2+25,50," ",-1));
        }
        for (int i = 0; i < 5; i++) {
            spawnTable.add(new add(stage[3]+i*200,0,50,50," ",1));
            spawnTable.add(new add(stage[3]+i*200,0,width,50," ",-1));
            spawnTable.add(new add(stage[3]+100+i*200,0,width/2+25,0,"ed ",1));
            spawnTable.add(new add(stage[3]+100+i*200,0,width/2+25,0,"ed ",-1));
        }

         
        //4.3
        for (int i = 0; i < 10; i++) {
            spawnTable.add(new add(stage[4]+i*100,2,50,100," ",1));
            spawnTable.add(new add(stage[4]+i*100,2,width-50,100," ",-1));
           
        }

        
        //5.2+3
        for (int i = 0; i < 5; i++) {
            spawnTable.add(new add(stage[5]+i*200,2,50,100," ",1));
            spawnTable.add(new add(stage[5]+i*200,2,width-50,100," ",-1));
           
        }
        for (int i = 0; i < 4; i++) {
            spawnTable.add(new add(stage[5]+150+i*300,1,width/2+25,50," ",1));
            spawnTable.add(new add(stage[5]+150+i*300,1,width/2+25,50," ",-1));
            
        }


        
        //6.4
        for (int i = 0; i < 20; i++) {
            spawnTable.add(new add(stage[6]+i*100,3,0,50," ",1));
            spawnTable.add(new add(stage[6]+i*100,3,width-50,50," ",-1));
            
        }
        for (int i = 0; i < 10; i++) {
            spawnTable.add(new add(stage[6]+i*200,4,0,0," ",1));
            spawnTable.add(new add(stage[6]+i*200,4,width-50,0," ",-1));
            
        }

        
        //7.2+4
            for (int i = 0; i < 20; i++) {
            spawnTable.add(new add(stage[7]+i*100,3,0,50," ",1));
            spawnTable.add(new add(stage[7]+i*100,3,width-50,50," ",-1));
            
        }
        for (int i = 0; i < 5; i++) {
            spawnTable.add(new add(stage[7]+i*400,4,0,0," ",1));
            spawnTable.add(new add(stage[7]+i*400,4,width-50,0," ",-1));
            
        }
        for (int i = 0; i < 3; i++) {
            spawnTable.add(new add(stage[7]+i*700,1,50,50," ",1));
            spawnTable.add(new add(stage[7]+i*700,1,width,50," ",-1));
            spawnTable.add(new add(stage[7]+300+i*600,1,width/2+25,50," ",1));
            spawnTable.add(new add(stage[7]+300+i*600,1,width/2+25,50," ",-1));

        }
       
        //8.5
            for (int i = 0; i < 4; i++) {
            spawnTable.add(new add(stage[8]+i*500,5,width/4,50," ",1));
            spawnTable.add(new add(stage[8]+150+i*500,5,width/2,50," ",-1));
            spawnTable.add(new add(stage[8]+300+i*500,5,3*width/4,50," ",1));


        }

         
        //9.1+3+5
             for (int i = 0; i < 4; i++) {
                spawnTable.add(new add(stage[9]+i*100,0,50,50," ",1));
                spawnTable.add(new add(stage[9]+i*100,0,width,50," ",-1));
                spawnTable.add(new add(stage[9]+i*100,0,width/2+25,50," ",1));
                spawnTable.add(new add(stage[9]+i*100,0,width/2+25,50," ",-1));
             }
             for (int i = 0; i < 5; i++) {
            spawnTable.add(new add(stage[9]+300+i*200,2,50,100," ",1));
            spawnTable.add(new add(stage[9]+300+i*200,2,width-50,100," ",-1));
           
        }
        for (int i = 0; i < 2; i++) {
            spawnTable.add(new add(stage[9]+1000+i*600,5,width/4,50," ",1));
            spawnTable.add(new add(stage[9]+1000+i*600,5,width/2,50," ",-1));
            spawnTable.add(new add(stage[9]+1000+i*600,5,3*width/4,50," ",1));


        }
        //13.2+5
        for (int i = 0; i < 4; i++) {
            spawnTable.add(new add(stage[10]+150+i*300,1,width/2+25,50," ",1));
            spawnTable.add(new add(stage[10]+150+i*300,1,width/2+25,50," ",-1));
            
        }
        for (int i = 0; i < 2; i++) {
            spawnTable.add(new add(stage[10]+1000+i*600,5,width/4,50," ",1));
            spawnTable.add(new add(stage[10]+1000+i*600,5,width/2,50," ",-1));
            spawnTable.add(new add(stage[10]+1000+i*600,5,3*width/4,50," ",1));


        }
        spawnTable.add(new add(stage[11]+1,6,width/2,0," ",1));
        /* 
        
        
        //14.boss
        spawnTable.add(new add(100, 3, 0, 0, " ",1));
        spawnTable.add(new add(100, 3, width, 0, " ",-1));
        spawnTable.add(new add(200, 4, 200, 0, " ",1));
        spawnTable.add(new add(200,4, width-200, 0, " ",-1));
        spawnTable.add(new add(300, 1, 0, 0, " ",1));
        spawnTable.add(new add(300, 1, width, 0, " ",-1));

        spawnTable.add(new add(1000, 1, 580, 0, " ",1));
        spawnTable.add(new add(1000, 1, 620, 0, " ",-1));

        spawnTable.add(new add(1200, 0, 0, 0, " ",1));
        spawnTable.add(new add(1200, 0, width, 0, " ",-1));
        spawnTable.add(new add(1300, 0, width/2-20, 0, " ",1));
        spawnTable.add(new add(1300, 0, width/2+20, 0, " ",-1));

        spawnTable.add(new add(1200, 2, 0, 50, " ",1));
        spawnTable.add(new add(1200, 2, width, 50, " ",-1));

        spawnTable.add(new add(1500, 2, 580, 50, " ",1));
        spawnTable.add(new add(1500, 2, width, 50, " ",-1));

        spawnTable.add(new add(1800, 0, 0, 50, " ",1));
        spawnTable.add(new add(1800, 0, width, 50, " ",-1));
        spawnTable.add(new add(1900, 2, 0, 50, " ",1));
        spawnTable.add(new add(1900, 2, width, 50, " ",-1));
        spawnTable.add(new add(2000, 0, 0, 50, " ",1));
        spawnTable.add(new add(2000, 0, width, 50, " ",-1));
        spawnTable.add(new add(2100, 2, 0, 50, " ",1));
        spawnTable.add(new add(2100, 2, width, 50, " ",-1));
        spawnTable.add(new add(2200, 0, 0, 50, " ",1));
        spawnTable.add(new add(2200, 0, width, 50, " ",-1));
*/
    }
    EnemyManager em;
    
    public void spawnAsTime(EnemyManager EM){
        em=EM;
        cliker+=1;
        /*for (int i = 0; i < spawnTable.size(); i++) {
            if(cliker==spawnTable[i].time){

            }
        }*/
        for(add it : spawnTable){
            if(cliker==it.time){
                it.add_em();
            }
        }
        

    }
    private class add{
        public int t,xx,yy;
        public int time;
        int dd;
        String ss;
        public add(int tt,int type,int x,int y,String s ,int d){
            time=tt;
            t=type;
            xx=x;
            yy=y;
            ss=s;
            dd=d;
        }
        public void add_em(){
            em.addEnemy(t,xx,yy,ss,dd);
        }
    }
}
