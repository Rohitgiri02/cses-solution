import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int[] applicant = new int[n];
        int[] apartment = new int[m];

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++){
            applicant[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < m; i++){
            apartment[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(applicant);
        Arrays.sort(apartment);

        int i = 0, j = 0, count = 0;

        while(i < n && j < m){
            if(apartment[j] < applicant[i] - k){
                j++;
            }
            else if(apartment[j] > applicant[i] + k){
                i++;
            }
            else{
                count++;
                i++;
                j++;
            }
        }

        System.out.println(count);
    }
}