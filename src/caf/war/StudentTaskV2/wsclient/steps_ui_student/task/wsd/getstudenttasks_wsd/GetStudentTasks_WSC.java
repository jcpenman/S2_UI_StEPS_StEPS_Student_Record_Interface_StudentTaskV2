package caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getstudenttasks_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getstudenttasks_wsd.IgetStudentTasks_WSD_PortType.getStudentTasks.
 */
@ManagedBean(name = "GetStudentTasks")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetStudentTasks_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4977839419653135360L;

	/**
	 * Default constructor
	 */
	public GetStudentTasks_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getstudenttasks_wsd.IgetStudentTasks_WSD_PortType.class, // port type proxy class
			"getStudentTasks", // method to invoke
			new String[] { "getStudentTasks", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getstudenttasks_wsd.getStudentTasks.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getStudentTasks_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getStudentTasks_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2060382996093406208L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getstudenttasks_wsd.getStudentTasks getStudentTasks  = new  caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getstudenttasks_wsd.getStudentTasks() ;

		public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getstudenttasks_wsd.getStudentTasks getGetStudentTasks() {
			return getStudentTasks;
		}

		public void setGetStudentTasks(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getstudenttasks_wsd.getStudentTasks getStudentTasks) {
			this.getStudentTasks = getStudentTasks;
		} 	
		
	}
	
	
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	
	/**
	 * Return method invocation result
	 */
	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getstudenttasks_wsd.studtasks[] getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getstudenttasks_wsd.studtasks[])result;
	}
	

		
}