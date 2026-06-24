/**
 * 
 */
package caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd;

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
 * caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.IgetWorkQueues_WSD_PortType.getWorkQueues.
 */
@ManagedBean(name = "GetWorkQueues")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetWorkQueues_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6790539244845232128L;

	/**
	 * Default constructor
	 */
	public GetWorkQueues_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.IgetWorkQueues_WSD_PortType.class, // port type proxy class
			"getWorkQueues", // method to invoke
			new String[] { "getWorkQs", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.getWorkQs.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getWorkQueues_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getWorkQueues_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.getWorkQsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4617149666161416192L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.getWorkQs getWorkQs  = new  caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.getWorkQs() ;

		public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.getWorkQs getGetWorkQs() {
			return getWorkQs;
		}

		public void setGetWorkQs(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.getWorkQs getWorkQs) {
			this.getWorkQs = getWorkQs;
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
	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.getWorkQsResponse getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.getWorkQsResponse)result;
	}
	

		
}