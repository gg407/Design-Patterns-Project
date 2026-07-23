package Behavioural.ChainofResp;

public class HrEvalHandler extends BaseHandler{

    private void ToNext(JobApplication requst){
        if (nextHandler != null){

            nextHandler.HandleRequst(requst);
        }
        else {
            System.out.println("End  By HR");
        }
    }

    @Override
    public void HandleRequst(JobApplication requst) {

        if (requst.getJobCode().equals("456") ){
            requst.setComments("HR Comment");
            System.out.println(requst.getComments());
            ToNext(requst);
            }else {
            ToNext(requst);
        }

    }
}
