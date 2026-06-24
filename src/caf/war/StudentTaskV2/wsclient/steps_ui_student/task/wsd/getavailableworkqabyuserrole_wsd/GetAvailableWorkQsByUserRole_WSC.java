package caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.IgetAvailableWorkQaByUserRole_WSD_PortType.getAvailableWorkQsByUserRole.
 */
@ManagedBean(name = "GetAvailableWorkQsByUserRole")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetAvailableWorkQsByUserRole_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7144950953219690496L;

	/**
	 * Default constructor
	 */
	public GetAvailableWorkQsByUserRole_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.IgetAvailableWorkQaByUserRole_WSD_PortType.class, // port type proxy class
			"getAvailableWorkQsByUserRole", // method to invoke
			new String[] { "getAvailableWorkQsByUserRole", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.getAvailableWorkQsByUserRole.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getAvailableWorkQaByUserRole_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getAvailableWorkQaByUserRole_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.getAvailableWorkQsByUserRoleResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4783383251134466048L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.getAvailableWorkQsByUserRole getAvailableWorkQsByUserRole  = new  caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.getAvailableWorkQsByUserRole() ;

		public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.getAvailableWorkQsByUserRole getGetAvailableWorkQsByUserRole() {
			return getAvailableWorkQsByUserRole;
		}

		public void setGetAvailableWorkQsByUserRole(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.getAvailableWorkQsByUserRole getAvailableWorkQsByUserRole) {
			this.getAvailableWorkQsByUserRole = getAvailableWorkQsByUserRole;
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
	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.getAvailableWorkQsByUserRoleResponse getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.getAvailableWorkQsByUserRoleResponse)result;
	}
	

		
}