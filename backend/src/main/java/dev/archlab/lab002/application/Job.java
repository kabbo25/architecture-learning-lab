package dev.archlab.lab002.application;

public abstract class Job {

    public final void execute(Long jobId) {
        validateCaller();
        doWork(jobId);
    }

    private void validateCaller() {
        // Frames: validateCaller <- execute <- the caller of execute
        Class<?> caller = StackWalker
                .getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE)
                .walk(frames -> frames.skip(2).findFirst())
                .orElseThrow()
                .getDeclaringClass();

        if (caller != JobExecutor.class) {
            throw new IllegalStateException("Job must be executed through JobExecutor");
        }
    }

    protected abstract void doWork(Long jobId);
}
