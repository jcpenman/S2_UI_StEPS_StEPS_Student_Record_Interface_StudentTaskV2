/**
 * 
 */
package caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.setqacount_wsd;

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
 * caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.setqacount_wsd.IsetQACount_WSD_PortType.setQACount.
 */
@ManagedBean(name = "SetQACount")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class SetQACount_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7669311285286790144L;

	/**
	 * Default constructor
	 */
	public SetQACount_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.setqacount_wsd.IsetQACount_WSD_PortType.class, // port type proxy class
			"setQACount", // method to invoke
			new String[] { "setQACount", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.setqacount_wsd.setQACount.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setQACount_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setQACount_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.setqacount_wsd.setQACountResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7734343698836929536L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.setqacount_wsd.setQACount setQACount  = new  caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.setqacount_wsd.setQACount() ;

		public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.setqacount_wsd.setQACount getSetQACount() {
			return setQACount;
		}

		public void setSetQACount(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.setqacount_wsd.setQACount setQACount) {
			this.setQACount = setQACount;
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
	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.setqacount_wsd.setQACountResponse getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.setqacount_wsd.setQACountResponse)result;
	}
	

		
}