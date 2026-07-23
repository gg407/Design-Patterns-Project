package Behavioural.ChainofResp;

public class Program {
    public static void main(String[] args) {
        JobApplication jobApplication = new JobApplication();
        jobApplication.setApplicantName("Mohamed Adel");
        jobApplication.setJobTitle("Java Developer");
        jobApplication.setJobCode("123");

        HrEvalHandler hrEvalHandler = new HrEvalHandler();
        TechEvalHandler techEvalHandler = new TechEvalHandler();
        techEvalHandler.SetNext(hrEvalHandler);

        techEvalHandler.HandleRequst(jobApplication);


    }
}
