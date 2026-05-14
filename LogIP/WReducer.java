import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class WReducer extends Reducer<Text, IntWritable, Text, IntWritable> {

    int maxCount = 0;
    String maxIP = "";

    public void reduce(Text key, Iterable<IntWritable> values, Context context)
            throws IOException, InterruptedException {

        int sum = 0;

        // count occurrences
        for (IntWritable val : values) {
            sum += val.get();
        }

        // check max
        if (sum > maxCount) {
            maxCount = sum;
            maxIP = key.toString();
        }
    }

    // called once after all reduce
    protected void cleanup(Context context)
            throws IOException, InterruptedException {

        context.write(new Text(maxIP), new IntWritable(maxCount));
    }
}