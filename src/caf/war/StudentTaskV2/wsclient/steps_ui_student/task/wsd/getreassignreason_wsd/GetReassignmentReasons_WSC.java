/**
 * 
 */
package caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd;

/**
 * @author BSU-User
 *
 */

import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.IgetReassignReason_WSD_PortType.getReassignmentReasons.
 */
@ManagedBean(name = "GetReassignmentReasons")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetReassignmentReasons_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4408176611927515136L;

	/**
	 * Default constructor
	 */
	public GetReassignmentReasons_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.IgetReassignReason_WSD_PortType.class, // port type proxy class
			"getReassignmentReasons", // method to invoke
			new String[] { "getReassignReason", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.getReassignReason.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getReassignReason_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getReassignReason_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.getReassignReasonResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3651385880202679296L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.getReassignReason getReassignReason  = new  caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.getReassignReason() ;

		public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.getReassignReason getGetReassignReason() {
			return getReassignReason;
		}

		public void setGetReassignReason(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.getReassignReason getReassignReason) {
			this.getReassignReason = getReassignReason;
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
	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.getReassignReasonResponse getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.getReassignReasonResponse)result;
	}
	

		
}