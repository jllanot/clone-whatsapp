package ec.com.smx.wp.exception;

/**
 * WpRoot Exception Class.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0.0
 */
public class WpRootException extends Exception {

    private static final long serialVersionUID = 3263046821289003394L;

    /**
     * Constructor.
     */
    public WpRootException() {
        super();
    }

    /**
     * Constructor with args.
     *
     * @param message The message
     * @param cause The cause
     */
    public WpRootException(String message, Throwable cause) {
        super(message, cause);
    }

}
