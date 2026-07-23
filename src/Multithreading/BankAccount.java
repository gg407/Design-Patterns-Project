package Multithreading;

/* solution for deadlock in Mulithreading
*/



class BankAccount {
    double balance;

    void transfer(BankAccount to, double amt) {
        // تحديد الترتيب بناءً على الهوية الفريدة لكل كائن بالذاكرة
        int fromHash = System.identityHashCode(this);
        int toHash = System.identityHashCode(to);

        if (fromHash < toHash) {
            synchronized (this) {
                synchronized (to) {
                    executeTransfer(to, amt);
                }
            }
        } else if (fromHash > toHash) {
            synchronized (to) {
                synchronized (this) {
                    executeTransfer(to, amt);
                }
            }
        } else {
            // في حالة نادرة جداً لو تساوى الـ HashCode، نستخدم قفل ثالث لمنع الـ Deadlock
            synchronized (TieLock.class) {
                synchronized (this) {
                    synchronized (to) {
                        executeTransfer(to, amt);
                    }
                }
            }
        }
    }

    private void executeTransfer(BankAccount to, double amt) {
        this.balance -= amt;
        to.balance += amt;
    }

    // كائن داخلي يُستخدم فقط كقفل في حالة التساوي النادرة
    private static class TieLock {}
}