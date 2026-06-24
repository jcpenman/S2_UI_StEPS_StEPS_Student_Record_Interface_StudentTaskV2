package caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.IreassignToUser_WSD_PortType.reassignToUser.
 */
@ManagedBean(name = "ReassignToUser")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class ReassignToUser_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4568719091460211712L;

	/**
	 * Default constructor
	 */
	public ReassignToUser_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.IreassignToUser_WSD_PortType.class, // port type proxy class
			"reassignToUser", // method to invoke
			new String[] { "reassignToUser", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.reassignToUser.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:reassignToUser_WSD.wsdl");
		setMapUrls(new String[] { "classpath:reassignToUser_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.reassignToUserResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2311554002780831744L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.reassignToUser reassignToUser  = new  caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.reassignToUser() ;

		public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.reassignToUser getReassignToUser() {
			return reassignToUser;
		}

		public void setReassignToUser(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.reassignToUser reassignToUser) {
			this.reassignToUser = reassignToUser;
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
	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.reassignToUserResponse getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.reassignToUserResponse)result;
	}
	

		
}