package caf.war.StudentTaskV2.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.StudentTaskV2.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.IauditEmployeeActivityWSD_PortType.auditEmployeeActivity.
 */
@ManagedBean(name = "AuditEmployeeActivity")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class AuditEmployeeActivity_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4859516066773606400L;

	/**
	 * Default constructor
	 */
	public AuditEmployeeActivity_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.IauditEmployeeActivityWSD_PortType.class, // port type proxy class
			"auditEmployeeActivity", // method to invoke
			new String[] { "auditEmployeeActivity", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.auditEmployeeActivity.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:auditEmployeeActivityWSD.wsdl");
		setMapUrls(new String[] { "classpath:auditEmployeeActivityWSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.StudentTaskV2.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.auditEmployeeActivityResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8614520651116337152L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.auditEmployeeActivity auditEmployeeActivity  = new  caf.war.StudentTaskV2.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.auditEmployeeActivity() ;

		public caf.war.StudentTaskV2.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.auditEmployeeActivity getAuditEmployeeActivity() {
			return auditEmployeeActivity;
		}

		public void setAuditEmployeeActivity(caf.war.StudentTaskV2.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.auditEmployeeActivity auditEmployeeActivity) {
			this.auditEmployeeActivity = auditEmployeeActivity;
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
	public caf.war.StudentTaskV2.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.auditEmployeeActivityResponse getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.auditEmployeeActivityResponse)result;
	}
	

		
}