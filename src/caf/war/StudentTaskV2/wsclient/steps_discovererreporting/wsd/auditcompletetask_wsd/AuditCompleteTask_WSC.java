package caf.war.StudentTaskV2.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.StudentTaskV2.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.IauditCompleteTask_WSD_PortType.auditCompleteTask.
 */
@ManagedBean(name = "AuditCompleteTask")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class AuditCompleteTask_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1078823056960502784L;

	/**
	 * Default constructor
	 */
	public AuditCompleteTask_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.IauditCompleteTask_WSD_PortType.class, // port type proxy class
			"auditCompleteTask", // method to invoke
			new String[] { "auditCompleteTask", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.auditCompleteTask.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:auditCompleteTask_WSD.wsdl");
		setMapUrls(new String[] { "classpath:auditCompleteTask_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.StudentTaskV2.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.auditCompleteTaskResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1291477282801725440L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.auditCompleteTask auditCompleteTask  = new  caf.war.StudentTaskV2.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.auditCompleteTask() ;

		public caf.war.StudentTaskV2.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.auditCompleteTask getAuditCompleteTask() {
			return auditCompleteTask;
		}

		public void setAuditCompleteTask(caf.war.StudentTaskV2.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.auditCompleteTask auditCompleteTask) {
			this.auditCompleteTask = auditCompleteTask;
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
	public caf.war.StudentTaskV2.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.auditCompleteTaskResponse getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.auditCompleteTaskResponse)result;
	}
	

		
}