package Behavioural.ChainofResp;

public class TechEvalHandler extends BaseHandler {

    private void ToNext(JobApplication requst){
        if (nextHandler != null){

            nextHandler.HandleRequst(requst);
        }
        else {
            System.out.println("End  By Technical");
        }
    }

    @Override
    public void HandleRequst(JobApplication requst) {
        if (requst.getJobCode().equals("123") ){
            requst.setComments("Technical Comment ");
            System.out.println(requst.getComments());
            ToNext(requst);
        }else{
            ToNext(requst);
        }

    }
}
