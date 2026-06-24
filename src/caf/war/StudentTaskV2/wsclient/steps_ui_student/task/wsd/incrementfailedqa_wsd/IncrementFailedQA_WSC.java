/**
 * 
 */
package caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd;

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
 * caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.IincrementFailedQA_WSD_PortType.incrementFailedQA.
 */
@ManagedBean(name = "IncrementFailedQA")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class IncrementFailedQA_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 893653586173921280L;

	/**
	 * Default constructor
	 */
	public IncrementFailedQA_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.IincrementFailedQA_WSD_PortType.class, // port type proxy class
			"incrementFailedQA", // method to invoke
			new String[] { "incFailedQA", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.incFailedQA.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:incrementFailedQA_WSD.wsdl");
		setMapUrls(new String[] { "classpath:incrementFailedQA_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.incFailedQAResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7278149955566556160L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.incFailedQA incFailedQA  = new  caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.incFailedQA() ;

		public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.incFailedQA getIncFailedQA() {
			return incFailedQA;
		}

		public void setIncFailedQA(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.incFailedQA incFailedQA) {
			this.incFailedQA = incFailedQA;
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
	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.incFailedQAResponse getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.incFailedQAResponse)result;
	}
	

		
}