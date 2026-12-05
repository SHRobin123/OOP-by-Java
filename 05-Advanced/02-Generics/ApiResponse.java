// =============================================================
// ApiResponse<T>: the kind of wrapper a real server sends back
// (used by Practice.java, Example 1).
// T is the type of the data inside: a Product, a Double balance, ...
// =============================================================

public class ApiResponse<T> {

    private boolean success;
    private T data;            // the actual result (null when there was an error)
    private String message;

    // private: other classes must use ok(...) or error(...) below
    private ApiResponse(boolean success, T data, String message) {
        this.success = success;
        this.data = data;
        this.message = message;
    }

    // GENERIC STATIC METHODS. A static method cannot use the class's T
    // (there is no object, so no T has been chosen yet), so each one
    // declares its own <T> before the return type.
    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(true, data, "OK");
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, null, message);
    }

    public boolean isSuccess() {
        return success;
    }

    public T getData() {
        return data;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        if (success) {
            return "SUCCESS -> " + data;
        }
        return "ERROR -> " + message;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java ApiResponse.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: ApiResponse
 *
 *  That is NOT a bug. ApiResponse is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। ApiResponse একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  ApiResponse prints NOTHING itself. Its toString() builds the text
 *  after the colon, and Practice prints it:
 *
 *  found = ApiResponse.ok(product)                 -> SUCCESS text
 *  missing = ApiResponse.error("No product ...")   -> ERROR text
 *  balance = ApiResponse.ok(15250.75)              -> SUCCESS text
 *     GET /products/P100 : SUCCESS -> Wireless Mouse (Tk 850.0)
 *     GET /products/P999 : ERROR -> No product with code P999
 *     GET /balance       : SUCCESS -> 15250.75
 *
 *  found.isSuccess() returns true and found.getData() returns the
 *  Product, so Practice can print:
 *     Price for 2 units  : 1700.0
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The constructor is private, so other classes cannot write
 *     new ApiResponse<>(...). They must use ok(...) or error(...).
 *     These are called static factory methods.
 *     বাংলায়: কনস্ট্রাক্টর private, তাই বাইরে থেকে new দিয়ে বানানো যায়
 *     না; ok() বা error() মেথড দিয়ে বানাতে হয়।
 *
 *  2. A static method cannot use the class's T (no object exists yet,
 *     so no T has been chosen). That is why ok() and error() write their
 *     own <T>. Remove it from ok() and javac says:
 *         error: non-static type variable T cannot be referenced from a static context
 *     বাংলায়: static মেথডে ক্লাসের T ব্যবহার করা যায় না, কারণ তখনো কোনো
 *     অবজেক্ট নেই। তাই প্রতিটি static মেথড নিজের <T> লিখে নেয়।
 *
 *  3. "Wireless Mouse (Tk 850.0)" is not written here. "SUCCESS -> " +
 *     data calls the data's own toString(), which is Product.toString().
 *     বাংলায়: "Wireless Mouse (Tk 850.0)" লেখাটা আসে Product-এর
 *     toString() থেকে; এখানে শুধু "SUCCESS -> " যোগ হয়।
 *
 *  4. An error response has data = null. That is why Practice checks
 *     isSuccess() before calling getData().getPrice(); on missing it
 *     would throw a NullPointerException.
 *     বাংলায়: error হলে data থাকে null। তাই আগে isSuccess() দেখে
 *     তারপর getData() ব্যবহার করা হয়, নাহলে NullPointerException হবে।
 */
