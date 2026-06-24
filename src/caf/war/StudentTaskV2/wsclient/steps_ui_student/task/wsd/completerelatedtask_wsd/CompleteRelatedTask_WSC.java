package caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.completerelatedtask_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.completerelatedtask_wsd.IcompleteRelatedTask_WSD_PortType.completeRelatedTask.
 */
@ManagedBean(name = "CompleteRelatedTask")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class CompleteRelatedTask_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 204451556330906624L;

	/**
	 * Default constructor
	 */
	public CompleteRelatedTask_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.completerelatedtask_wsd.IcompleteRelatedTask_WSD_PortType.class, // port type proxy class
			"completeRelatedTask", // method to invoke
			new String[] { "completeRelatedTask",  "result", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.completerelatedtask_wsd.completeRelatedTask.class,  electric.util.async.Async.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:completeRelatedTask_WSD.wsdl");
		setMapUrls(new String[] { "classpath:completeRelatedTask_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4956625998124372992L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.completerelatedtask_wsd.completeRelatedTask completeRelatedTask  = new  caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.completerelatedtask_wsd.completeRelatedTask() ;

		public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.completerelatedtask_wsd.completeRelatedTask getCompleteRelatedTask() {
			return completeRelatedTask;
		}

		public void setCompleteRelatedTask(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.completerelatedtask_wsd.completeRelatedTask completeRelatedTask) {
			this.completeRelatedTask = completeRelatedTask;
		} 	
		
	}
	
	
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	

		
}