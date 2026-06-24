/**
 * 
 */
package caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskpendstatuses_wsd;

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
 * caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskpendstatuses_wsd.IgetTaskPendStatuses_WSD_PortType.getTaskPendStatuses.
 */
@ManagedBean(name = "GetTaskPendStatuses")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetTaskPendStatuses_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 458476166750051328L;

	/**
	 * Default constructor
	 */
	public GetTaskPendStatuses_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskpendstatuses_wsd.IgetTaskPendStatuses_WSD_PortType.class, // port type proxy class
			"getTaskPendStatuses", // method to invoke
			new String[] { "getAppStatus", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskpendstatuses_wsd.getAppStatus.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getTaskPendStatuses_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getTaskPendStatuses_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskpendstatuses_wsd.getAppStatusResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 493346849419053056L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskpendstatuses_wsd.getAppStatus getAppStatus  = new  caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskpendstatuses_wsd.getAppStatus() ;

		public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskpendstatuses_wsd.getAppStatus getGetAppStatus() {
			return getAppStatus;
		}

		public void setGetAppStatus(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskpendstatuses_wsd.getAppStatus getAppStatus) {
			this.getAppStatus = getAppStatus;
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
	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskpendstatuses_wsd.getAppStatusResponse getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskpendstatuses_wsd.getAppStatusResponse)result;
	}
	

		
}