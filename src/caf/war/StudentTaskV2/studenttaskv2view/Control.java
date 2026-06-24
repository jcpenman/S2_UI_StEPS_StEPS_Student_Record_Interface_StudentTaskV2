package caf.war.StudentTaskV2.studenttaskv2view;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;

import caf.war.StudentTaskV2.studenttaskv2view.control.ButtonGroupController;

import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * This bean is responsible for holding information regarding the controlling of the portlets buttons
 * and text associated with any errors displayed in modal dialogs
 * @author BSU-User
 *
 */
@ManagedBean(name = "Control")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class Control extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {
	
	private java.lang.String errorDialogScript;
	private java.lang.Boolean requestComplete;
	private java.lang.Boolean isProcessorUser;
	private transient ButtonGroupController buttonGroupController = null;
	private static final String[][] BUTTONGROUPCONTROLLER_PROPERTY_BINDINGS = new String[][] {
	};

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setErrorDialogScript("");
    	this.setRequestComplete(false);
    	this.getButtonGroupController().resetButtonGroups();
   
    };
    
	public java.lang.String getErrorDialogScript()  {
		
		return errorDialogScript;
	}

	public void setErrorDialogScript(java.lang.String errorDialogScript)  {
		this.errorDialogScript = errorDialogScript;
	}

	public java.lang.Boolean getRequestComplete()  {
		
		return requestComplete;
	}

	public void setRequestComplete(java.lang.Boolean requestComplete)  {
		this.requestComplete = requestComplete;
	}

	public java.lang.Boolean getIsProcessorUser()  {
		
		return isProcessorUser;
	}

	public void setIsProcessorUser(java.lang.Boolean isProcessorUser)  {
		this.isProcessorUser = isProcessorUser;
	}

	public ButtonGroupController getButtonGroupController()  {
		if (buttonGroupController == null) {
		    buttonGroupController = (ButtonGroupController)resolveExpression("#{ButtonGroupController}");
		}
	
	    resolveDataBinding(BUTTONGROUPCONTROLLER_PROPERTY_BINDINGS, buttonGroupController, "buttonGroupController", false, false);
		return buttonGroupController;
	}

}