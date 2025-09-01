package ec.com.smx.wp.exception;

/**
 * WpRoot Runtime Exception Class.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0.0
 */
public class WpRootRuntimeException extends RuntimeException {

    private static final long serialVersionUID = 3263046821289003394L;

    /**
     * Constructor with args.
     *
     * @param message The message
     * @param cause The cause
     */
    public WpRootRuntimeException(String message, Throwable cause) {
        super(message, cause);
    }

}
