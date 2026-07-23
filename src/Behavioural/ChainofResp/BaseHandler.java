package Behavioural.ChainofResp;

 public abstract class BaseHandler {
    protected BaseHandler  nextHandler;

    public void SetNext(BaseHandler handler) {

        nextHandler = handler;
    }

    public abstract void HandleRequst(JobApplication requst);
}
