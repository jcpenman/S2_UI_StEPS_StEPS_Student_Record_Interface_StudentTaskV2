/**
 * 
 */
package caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd;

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
 * caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.IreassignToTLQ_WSD_PortType.reassignToTLQ.
 */
@ManagedBean(name = "ReassignToTLQ")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class ReassignToTLQ_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2356391063677832192L;

	/**
	 * Default constructor
	 */
	public ReassignToTLQ_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.IreassignToTLQ_WSD_PortType.class, // port type proxy class
			"reassignToTLQ", // method to invoke
			new String[] { "reassignToTLQ", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.reassignToTLQ.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:reassignToTLQ_WSD.wsdl");
		setMapUrls(new String[] { "classpath:reassignToTLQ_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.reassignToTLQResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 550488962937230336L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.reassignToTLQ reassignToTLQ  = new  caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.reassignToTLQ() ;

		public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.reassignToTLQ getReassignToTLQ() {
			return reassignToTLQ;
		}

		public void setReassignToTLQ(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.reassignToTLQ reassignToTLQ) {
			this.reassignToTLQ = reassignToTLQ;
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
	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.reassignToTLQResponse getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.reassignToTLQResponse)result;
	}
	

		
}