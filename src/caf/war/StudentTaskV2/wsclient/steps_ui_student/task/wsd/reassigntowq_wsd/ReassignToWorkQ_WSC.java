package caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.IreassignToWQ_WSD_PortType.reassignToWorkQ.
 */
@ManagedBean(name = "ReassignToWorkQ")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class ReassignToWorkQ_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 752586774463006720L;

	/**
	 * Default constructor
	 */
	public ReassignToWorkQ_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.IreassignToWQ_WSD_PortType.class, // port type proxy class
			"reassignToWorkQ", // method to invoke
			new String[] { "reassignToWorkQ", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.reassignToWorkQ.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:reassignToWQ_WSD.wsdl");
		setMapUrls(new String[] { "classpath:reassignToWQ_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.reassignToWorkQResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1205072750427237376L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.reassignToWorkQ reassignToWorkQ  = new  caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.reassignToWorkQ() ;

		public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.reassignToWorkQ getReassignToWorkQ() {
			return reassignToWorkQ;
		}

		public void setReassignToWorkQ(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.reassignToWorkQ reassignToWorkQ) {
			this.reassignToWorkQ = reassignToWorkQ;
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
	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.reassignToWorkQResponse getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.reassignToWorkQResponse)result;
	}
	

		
}